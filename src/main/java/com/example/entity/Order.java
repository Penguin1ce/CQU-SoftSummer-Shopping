package com.example.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Order {
    private Long id;

    private Integer aid;          // 用户 ID

    private String outTradeNo;
    private String subject;
    private String totalAmount;
    private String description;

    private String payStatus = "UNPAID";   // ← 新增

    private String timeoutExpress = "10m";
    private String productCode = "FAST_INSTANT_TRADE_PAY";

    private LocalDateTime createdAt;
    private LocalDateTime paidAt;
    private String alipayTradeNo;
    private String trackingNumber; // 物流单号
    // 物流信息
    private String receiverName;
    private String receiverAddr;
    private String receiverPhone;
    private String receiverEmail;

}
