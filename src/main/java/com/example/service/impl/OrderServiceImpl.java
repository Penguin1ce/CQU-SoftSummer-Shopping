package com.example.service.impl;

import com.example.entity.Order;
import com.example.mapper.OrderMapper;
import com.example.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public Order create(Order order) {
        orderMapper.insert(order);
        return order;
    }

    @Override
    public Order findByOutTradeNo(String outTradeNo) {
        return orderMapper.selectByOutTradeNo(outTradeNo);
    }

    @Override
    @Transactional
    public boolean markPaid(String outTradeNo, String alipayTradeNo) {
        return orderMapper.markPaid(outTradeNo, alipayTradeNo) == 1;
    }
}

