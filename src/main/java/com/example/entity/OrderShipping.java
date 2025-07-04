package com.example.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderShipping {
    private Long id;
    private Long orderId;
    private String receiverName;
    private String receiverPhone;
    private String receiverAddr;
    private String shipper;
    private String trackingNo;
    private String shipStatus;
    private LocalDateTime shippedAt;
    private LocalDateTime receivedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
