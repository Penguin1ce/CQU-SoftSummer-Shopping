package com.example.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishlistItem {
    private Long id;
    private Integer aid;
    private Long productId;
    private LocalDateTime createdAt;

    /**
     * 关联 Product，方便 Thymeleaf 直接 item.product.xxx
     */
    private Product product;
}
