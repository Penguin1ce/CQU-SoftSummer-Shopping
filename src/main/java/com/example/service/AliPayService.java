package com.example.service;

import com.alipay.api.AlipayApiException;
import com.example.entity.AliPayDTO;
import com.example.entity.Order;

/**
 * 支付宝支付服务接口
 */
public interface AliPayService {

    /**
     * 发起支付宝支付请求
     *
     * @param order 订单对象（含订单号、金额、标题等）
     * @return 支付跳转表单（HTML 字符串）
     * @throws AlipayApiException 支付宝 SDK 异常
     */
    String aliPay(AliPayDTO order) throws AlipayApiException;
}

