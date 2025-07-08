package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetail {
    private Long id;
    private Long productId;
    private String detail;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
