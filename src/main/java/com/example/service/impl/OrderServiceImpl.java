package com.example.service.impl;

import com.example.entity.Order;
import com.example.entity.OrderShipping;
import com.example.mapper.OrderMapper;
import com.example.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    @Override
    public List<Order> findByAccountId(Integer accountId) {
        return orderMapper.findByAccountId(accountId);
    }

    @Override
    public Order findById(Long id) {
        return orderMapper.findById(id);
    }

    @Override
    public Order findByAidAndId(Integer aid, Long id) {
        return orderMapper.findByAidandid(aid, id);
    }

}

