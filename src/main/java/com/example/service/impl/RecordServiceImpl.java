package com.example.service.impl;

import com.example.entity.CartItem;
import com.example.entity.OrderProductStats;
import com.example.entity.Product;
import com.example.mapper.ProductMapper;
import com.example.mapper.RecordOrderMapper;
import com.example.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {

    @Autowired
    private RecordOrderMapper recordOrderMapper;

    @Autowired
    private ProductMapper productMapper; // 假设有一个 ProductMapper 用于查询商品信息


    @Override
    public void recordOrderItem(Long aid, Long orderId, List<CartItem> cartItems) {
        for (CartItem item : cartItems) {
            OrderProductStats stats = new OrderProductStats();
            stats.setAid(aid);
            stats.setOrderId(orderId);
            stats.setProductId(Long.valueOf(item.getProductId()));
            stats.setPrice(item.getProduct().getPrice());
            stats.setQuantity(item.getQuantity());
            stats.setRecordedAt(LocalDateTime.now());
            recordOrderMapper.insert(stats);
        }
    }

    @Override
    public List<OrderProductStats> getOrderProductStats(Long aid, Long orderId) {

        List<OrderProductStats> statsList = recordOrderMapper.getOrderProductStats(aid, orderId);
        for (OrderProductStats stats : statsList) {
            Product product = productMapper.selectProductById(Math.toIntExact(stats.getProductId()));
            stats.setProduct(product);
        }
        return statsList;
    }

    @Override
    public List<OrderProductStats> getOrderProductStatsByOrderId(Long orderId) {
        return recordOrderMapper.getOrderProductStatsByOrderId(orderId);
    }
}
