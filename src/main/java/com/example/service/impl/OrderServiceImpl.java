package com.example.service.impl;

import com.example.entity.Order;
import com.example.entity.OrderShipping;
import com.example.mapper.OrderMapper;
import com.example.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
    public Order findByoutTradeNo(String outTradeNo) {
        return orderMapper.findByOutTradeNo(outTradeNo);
    }

    @Override
    public Order findByAidAndId(Integer aid, Long id) {
        return orderMapper.findByAidandid(aid, id);
    }

    @Override
    public int getCount() {
        return orderMapper.getCount();
    }

    @Override
    public int getAllUnshippedCount() {
        return orderMapper.getAllUnshippedCount();
    }

    @Override
    public BigDecimal getTodayIncome() {
        return orderMapper.getTodayRevenue();
    }

    @Override
    public Map<String, BigDecimal> getLast5DaysRevenue() {
        List<Map<String, Object>> raw = orderMapper.getLast5DaysRevenue();

        Map<String, BigDecimal> result = new LinkedHashMap<>();
        LocalDate today = LocalDate.now();

        // 补全过去5天
        for (int i = 4; i >= 0; i--) {
            String day = today.minusDays(i).toString(); // yyyy-MM-dd
            result.put(day, BigDecimal.ZERO);
        }

        // 填充数据库结果
        for (Map<String, Object> entry : raw) {
            String date = entry.get("date").toString();
            BigDecimal total = (BigDecimal) entry.get("total");
            result.put(date, total);
        }
        return result;
    }

    @Override
    public Map<String, Integer> getLast5DaysOrderCount() {
        List<Map<String, Object>> raw = orderMapper.getLast5DaysOrderCount();
        Map<String, Integer> result = new LinkedHashMap<>();
        LocalDate today = LocalDate.now();

        // 补齐5天
        for (int i = 4; i >= 0; i--) {
            String date = today.minusDays(i).toString();
            result.put(date, 0);
        }

        for (Map<String, Object> entry : raw) {
            String date = entry.get("date").toString();
            Integer count = ((Number) entry.get("count")).intValue();
            result.put(date, count);
        }

        return result;
    }

    @Override
    public List<Order> findAllOrders() {
        return orderMapper.findAllOrders();
    }

    @Override
    public int updateTrackingNumber(Long id, String trackingNumber) {
        return orderMapper.updateTrackingNumber(id, trackingNumber);
    }

}

