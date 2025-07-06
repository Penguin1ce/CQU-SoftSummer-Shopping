package com.example.service.impl;

import com.example.entity.OrderShipping;
import com.example.mapper.OrderShippingMapper;
import com.example.service.OrderShippingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderShippingServiceImpl implements OrderShippingService {
    @Autowired
    private OrderShippingMapper orderShippingMapper;

    @Override
    public OrderShipping create(OrderShipping orderShipping) {
        orderShippingMapper.insert(orderShipping);
        return orderShipping; // 插入后会带上生成的 id
    }

    @Override
    public OrderShipping findByAid(Long aid) {
        return orderShippingMapper.findByAid(aid);
    }

    @Override
    public OrderShipping findById(Long id) {
        return orderShippingMapper.findById(id);
    }

    @Override
    public boolean update(OrderShipping orderShipping) {
        return orderShippingMapper.update(orderShipping) > 0;
    }

    @Override
    public boolean updateByAid(OrderShipping shipping) {
        OrderShipping existing = orderShippingMapper.findByAid((long) shipping.getAid());
        if (existing == null) {
            return orderShippingMapper.insert(shipping) > 0;
        } else {
            return orderShippingMapper.updateByAid(shipping) > 0;
        }
    }

}
