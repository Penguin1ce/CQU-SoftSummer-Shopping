package com.example.service.impl;

import com.alipay.api.AlipayApiException;
import com.example.config.Alipay;
import com.example.entity.AliPayDTO;
import com.example.entity.Order;
import com.example.service.AliPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AliPayServiceImpl implements AliPayService {
    @Autowired
    private Alipay alipay;

    @Override
    public String aliPay(AliPayDTO order) throws AlipayApiException {

        return alipay.pay(order);
    }
}
