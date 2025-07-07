package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryV0 {
    private Integer id;        // 类别主键
    private String name;      // 类别名称
    private Long prodCount; // 该类别下商品数量
}
