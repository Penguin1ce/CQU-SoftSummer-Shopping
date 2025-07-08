package com.example.service;

import com.example.entity.CartItem;
import com.example.entity.OrderProductStats;

import java.util.List;

public interface RecordService {
    void recordOrderItem(Long aid, Long orderId, List<CartItem> cartItems);

    List<OrderProductStats> getOrderProductStats(Long aid, Long orderId);

    List<OrderProductStats> getOrderProductStatsByOrderId(Long orderId);
}
