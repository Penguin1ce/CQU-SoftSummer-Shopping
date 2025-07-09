package com.example.entity;

import lombok.Data;

import java.util.List;

@Data
public class ChatResponse {
    private boolean success;            // 请求是否成功
    private List<ChatMessage> messages; // 最新的一轮对话消息
    private String error;
}
