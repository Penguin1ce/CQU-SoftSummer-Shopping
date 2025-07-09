package com.example.controller.pages;

import com.example.entity.ChatMessage;
import com.example.entity.ChatResponse;
import com.example.entity.Product;
import com.example.entity.ProductRankDTO;
import com.example.service.AIService;
import com.example.service.ProductService;
import com.example.service.RankService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Autowired
    private AIService aiService;

    @Autowired
    private RankService rankService;

    @Autowired
    private ProductService productService;

    /**
     * 普通问答接口，返回一次性 JSON，内部带了 system 提示词 + 热销商品列表
     */
    @PostMapping("/ask")
    public ResponseEntity<ChatResponse> ask(@RequestParam String question) {
        ChatResponse resp = new ChatResponse();
        try {
            // 1. 系统角色提示
            String systemPrompt = "你是“天下淘商城”的智能导购助手，" +
                    "下面我将给你商城里当前所有商品及热销榜单，" +
                    "请结合这些信息回答用户问题。";

            // 2. 构造热销榜
            List<ProductRankDTO> hot = rankService.topSold(10);
            StringBuilder hotList = new StringBuilder("最近30天最畅销商品：\n");
            for (int i = 0; i < hot.size(); i++) {
                ProductRankDTO p = hot.get(i);
                hotList.append(i + 1)
                        .append(". ")
                        .append(p.getName())
                        .append(" (销量:")
                        .append(p.getSoldQty())
                        .append(")\n");
            }

            // 3. 获取所有商品并过滤掉时间字段
            List<Product> all = productService.getProductList();
            List<Map<String, Object>> filtered = all.stream().map(p -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", p.getId());
                m.put("sku", p.getSku());
                m.put("name", p.getName());
                m.put("description", p.getDescription());
                m.put("price", p.getPrice());
                m.put("stock_quantity", p.getStock_quantity());
                m.put("category_id", p.getCategoryId());
                return m;
            }).collect(Collectors.toList());


            // 4. 序列化成 JSON，不包含日期字段
// ↓ 不再使用 JavaTimeModule
            ObjectMapper mapper = new ObjectMapper();
            String allJson = mapper.writeValueAsString(filtered);
            String allProductsMsg = "当前商城商品列表(JSON格式)：\n" + allJson;

            // 5. 组装发送给 AI 的消息：system, system, system, user
            List<ChatMessage> msgs = new ArrayList<>();
            msgs.add(new ChatMessage("system", systemPrompt));
            msgs.add(new ChatMessage("system", hotList.toString()));
            msgs.add(new ChatMessage("system", allProductsMsg));
            msgs.add(new ChatMessage("user", question));

            // 6. 调用带上下文的接口
            String answer = aiService.askWithHistory(msgs);

            // 7. 构造响应，仅返回 user + assistant
            List<ChatMessage> out = List.of(
                    new ChatMessage("user", question),
                    new ChatMessage("assistant", answer)
            );
            resp.setSuccess(true);
            resp.setMessages(out);
            return ResponseEntity.ok(resp);

        } catch (Exception e) {
            resp.setSuccess(false);
            resp.setError(e.getMessage());
            return ResponseEntity.status(500).body(resp);
        }
    }
}