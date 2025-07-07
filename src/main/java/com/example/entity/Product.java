package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    /**
     * 产品主键
     */
    private Long id;
    /**
     * 库存单位 SKU，唯一
     */
    private String sku;
    /**
     * 产品名称
     */
    private String name;
    /**
     * 产品详情
     */
    private String description;
    /**
     * 单价
     */
    private BigDecimal price;
    /**
     * 库存数量
     */
    private Integer stock_quantity;
    /**
     * 创建时间
     */
    private LocalDateTime created_at;
    /**
     * 更新时间
     */
    private LocalDateTime updated_at;
    /**
     * 图片存储的位置
     **/
    private String image_url;

    private Integer categoryId;
}
