package com.example.service;

import com.example.entity.OrderShipping;

public interface OrderShippingService {
    OrderShipping create(OrderShipping orderShipping);

    OrderShipping findByAid(Long aid);

    OrderShipping findById(Long id);

    boolean update(OrderShipping orderShipping);

    boolean updateByAid(OrderShipping shipping);
}
