package com.example.controller;

import com.alipay.api.AlipayApiException;
import com.example.entity.Order;
import com.example.service.AliPayService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 支付宝支付控制器（沙箱环境）
 */
@CrossOrigin
@RestController
@RequestMapping("/order")
public class PayController {

    @Autowired
    private AliPayService aliPayService;

    /**
     * 支付宝支付接口（POST 调用）
     *
     * @param outTradeNo  商户订单号（唯一）
     * @param subject     订单标题
     * @param totalAmount 支付金额（单位：元）
     * @param description 商品描述
     * @return 支付跳转表单 HTML
     * @throws AlipayApiException SDK 抛出的异常
     */
    @PostMapping("/alipay")
    public String alipay(
            @RequestParam String outTradeNo,
            @RequestParam String subject,
            @RequestParam String totalAmount,
            @RequestParam(required = false) String description
    ) throws AlipayApiException {

        // 构造订单对象
        Order order = new Order();
        order.setOut_trade_no(outTradeNo);
        order.setSubject(subject);
        order.setTotal_amount(totalAmount);
        order.setDescription(description);

        System.out.println("提交订单：" + order);

        // 发起支付宝支付
        return aliPayService.aliPay(order);
    }

    @GetMapping("/testpay")
    public void testPay(HttpServletResponse response) throws Exception {
        Order order = new Order();
        order.setOut_trade_no("TEST" + System.currentTimeMillis()); // 唯一订单号
        order.setSubject("测试商品");
        order.setTotal_amount("0.01");
        order.setDescription("支付宝沙箱测试订单");

        String form = aliPayService.aliPay(order); // 获取支付表单

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().write(form);
        response.getWriter().flush();
        response.getWriter().close();
    }

}
