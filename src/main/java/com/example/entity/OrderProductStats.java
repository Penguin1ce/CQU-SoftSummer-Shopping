package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductStats {
    private Long id;             // 主键

    private Long aid;            // 用户 ID

    private Long orderId;        // 订单 ID，对应 order_info.id

    private Long productId;      // 商品 ID

    private Integer quantity;    // 数量

    private BigDecimal price;         // 商品价格（下单时）

    private LocalDateTime recordedAt; // 记录时间（支付完成时记录）

    private Product product;

}
