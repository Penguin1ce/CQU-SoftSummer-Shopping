package com.example.entity;

import lombok.Data;

@Data
public class AliPayDTO {
    private String out_trade_no;      // 必填
    private String subject;           // 必填
    private String total_amount;      // 必填（字符串）
    private String description;       // 可空
    private String timeout_express = "10m";
    private String product_code = "FAST_INSTANT_TRADE_PAY";
}
