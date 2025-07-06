package com.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderShipping {
    private Long id;
    private Integer aid;
    private String receiverName;
    private String receiverAddr;
    private String receiverPhone;
    private String receiverEmail;
    private String receiverCompany;
    private String receiverPostcode;
    private LocalDateTime createdAt;
}
