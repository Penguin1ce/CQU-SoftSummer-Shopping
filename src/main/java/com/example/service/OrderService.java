package com.example.service;

import com.example.entity.Order;
import com.example.entity.OrderShipping;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;

public interface OrderService {

    Order create(Order order);

    Order findByOutTradeNo(String outTradeNo);

    boolean markPaid(String outTradeNo, String alipayTradeNo);

    List<Order> findByAccountId(Integer accountId);

    Order findById(Long id);

    Order findByoutTradeNo(String outTradeNo); // 根据用户ID查询订单

    Order findByAidAndId(Integer aid, Long id); // 新增方法，根据用户ID和订单ID查询订单

    int getCount();

    //获得未发货的订单总数
    int getAllUnshippedCount();

    BigDecimal getTodayIncome();

    Map<String, BigDecimal> getLast5DaysRevenue();

    Map<String, Integer> getLast5DaysOrderCount();

    List<Order> findAllOrders();

    int updateTrackingNumber(Long id, String trackingNumber);

}