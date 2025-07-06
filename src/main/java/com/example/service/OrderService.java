package com.example.service;

import com.example.entity.Order;
import com.example.entity.OrderShipping;

import java.util.List;

public interface OrderService {

    Order create(Order order);

    Order findByOutTradeNo(String outTradeNo);

    boolean markPaid(String outTradeNo, String alipayTradeNo);

    List<Order> findByAccountId(Integer accountId);

    Order findById(Long id);

}