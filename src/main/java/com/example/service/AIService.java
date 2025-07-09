package com.example.service;

import com.example.entity.ChatMessage;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.MediaType;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@Service
public class AIService {
    private static final String OPENAI_URL = "https://dzqc.link/v1/chat/completions";
    private static final String OPENAI_KEY = "sk-Hxbdr4JtXHmXAtK1d3Sec0B9yWseNGPwLr44DWnas3MwJ1t3";

    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * 普通问答：一次性返回字符串
     */
    public String ask(String question) {
        try {
            // 1. 构造请求体
            String payload = mapper.writeValueAsString(Map.of(
                    "model", "gpt-4o",
                    "messages", List.of(Map.of("role", "user", "content", question)),
                    "temperature", 0.8,
                    "stream", false
            ));
            RequestBody body = RequestBody.create(
                    payload,
                    MediaType.parse("application/json")
            );

            // 2. 构造并执行请求
            Request req = new Request.Builder()
                    .url(OPENAI_URL)
                    .addHeader("Authorization", "Bearer " + OPENAI_KEY)
                    .post(body)
                    .build();

            try (Response resp = client.newCall(req).execute()) {
                if (!resp.isSuccessful() || resp.body() == null) {
                    throw new RuntimeException("OpenAI 同步调用失败: HTTP " + resp.code());
                }

                // 3. 解析响应 JSON
                JsonNode root = mapper.readTree(resp.body().string());
                JsonNode choice = root.path("choices").get(0);
                JsonNode message = choice.path("message").path("content");
                if (message.isMissingNode()) {
                    throw new RuntimeException("OpenAI 返回格式异常: " + root.toString());
                }
                return message.asText().trim();
            }
        } catch (IOException e) {
            throw new RuntimeException("调用 OpenAI 同步接口出错", e);
        }
    }

    /**
     * 流式问答：把每个增量片段通过回调函数传递出去
     *
     * @param question 用户问题
     * @param handler  每个增量的回调
     */
    public void streamQuestion(String question, Consumer<String> handler) throws IOException {
        // 构造请求体
        String json = mapper.writeValueAsString(Map.of(
                "model", "gpt-4o",
                "messages", List.of(Map.of("role", "user", "content", question)),
                "stream", true
        ));
        RequestBody body = RequestBody.create(
                json,
                okhttp3.MediaType.parse("application/json")
        );

        Request req = new Request.Builder()
                .url(OPENAI_URL)
                .addHeader("Authorization", OPENAI_KEY)
                .post(body)
                .build();

        try (Response resp = client.newCall(req).execute()) {
            if (!resp.isSuccessful() || resp.body() == null) {
                throw new RuntimeException("OpenAI 调用失败: HTTP " + resp.code());
            }
            var reader = new BufferedReader(new InputStreamReader(resp.body().byteStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("data: ")) {
                    String payload = line.substring(6).trim();
                    if ("[DONE]".equals(payload)) break;
                    JsonNode node = mapper.readTree(payload);
                    JsonNode delta = node.get("choices")
                            .get(0)
                            .get("delta")
                            .get("content");
                    if (delta != null && !delta.isNull()) {
                        handler.accept(delta.asText());
                    }
                }
            }
        }
    }

    public String askWithHistory(List<ChatMessage> history) {
        try {
            // 1. 构造请求体 JSON
            String payload = mapper.writeValueAsString(Map.of(
                    "model", "gpt-4o",
                    "messages", history,      // system + system + user …
                    "temperature", 0.8,
                    "stream", false
            ));
            // 2. 准备 RequestBody
            MediaType mt = MediaType.get("application/json; charset=utf-8");
            RequestBody body = RequestBody.create(payload, mt);

            // 3. 构造并执行 HTTP 请求
            Request req = new Request.Builder()
                    .url(OPENAI_URL)
                    .addHeader("Authorization", "Bearer " + OPENAI_KEY)
                    .post(body)
                    .build();

            try (Response resp = client.newCall(req).execute()) {
                if (!resp.isSuccessful() || resp.body() == null) {
                    throw new RuntimeException("OpenAI 同步调用失败: HTTP " + resp.code());
                }
                // 4. 解析返回的 JSON
                String respText = resp.body().string();
                JsonNode root = mapper.readTree(respText);
                JsonNode content = root
                        .path("choices")
                        .get(0)
                        .path("message")
                        .path("content");
                if (content.isMissingNode()) {
                    throw new RuntimeException("OpenAI 返回格式异常: " + respText);
                }
                return content.asText().trim();
            }
        } catch (IOException e) {
            throw new RuntimeException("调用 OpenAI 带上下文接口出错", e);
        }
    }
}