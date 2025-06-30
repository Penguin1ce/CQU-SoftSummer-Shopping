package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Integer id;               // 主键
    private Integer aid;           // 用户 ID（关联 Account 表）
    private Integer productId;        // 商品 ID
    private Integer quantity;      // 商品数量
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Product product;       // 嵌套商品信息
}
