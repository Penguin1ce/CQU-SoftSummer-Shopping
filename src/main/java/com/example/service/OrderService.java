package com.example.service;

import com.example.entity.Order;

public interface OrderService {

    Order create(Order order);

    Order findByOutTradeNo(String outTradeNo);

    boolean markPaid(String outTradeNo, String alipayTradeNo);
}