package com.example.controller.pay;

import com.alipay.api.AlipayApiException;
import com.alipay.api.internal.util.AlipaySignature;
import com.example.entity.*;
import com.example.service.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 支付宝支付控制器（沙箱环境）
 */
@CrossOrigin
@Controller
@RequestMapping("/order")
@Slf4j
public class PayController {

    @Autowired
    private AliPayService aliPayService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private CartService cartService;
    @Autowired
    private OrderShippingService orderShippingService;

    @Autowired
    private UserService userService;

    @Autowired
    private RecordService recordService;

    @Value("${alipay.publicKey}")
    private String alipayPublicKey;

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
    @PostMapping(value = "/alipay", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String alipay(
            @RequestParam String outTradeNo,
            @RequestParam String subject,
            @RequestParam String totalAmount,
            @RequestParam(required = false) String description, @AuthenticationPrincipal UserDetails userDetails
    ) throws AlipayApiException {

        // 构造订单对象
        AliPayDTO order = new AliPayDTO();
        order.setOut_trade_no(outTradeNo);
        order.setSubject(subject);
        order.setTotal_amount(totalAmount);
        order.setDescription(description);
        Account account = userService.findByEmail(userDetails.getUsername());
        Order base_order = new Order();
        OrderShipping orderShipping = orderShippingService.findByAid((long) account.getAid());
        base_order.setAid(account.getAid());  // 设置用户ID
        base_order.setOutTradeNo(order.getOut_trade_no());
        base_order.setSubject(order.getSubject());
        base_order.setTotalAmount(order.getTotal_amount());
        base_order.setDescription(order.getDescription());
        base_order.setReceiverAddr(orderShipping.getReceiverAddr());
        base_order.setReceiverName(orderShipping.getReceiverName());
        base_order.setReceiverPhone(orderShipping.getReceiverPhone());
        base_order.setReceiverEmail(orderShipping.getReceiverEmail());
        orderService.create(base_order);  // 保存订单到数据库
        List<CartItem> cartItems = cartService.getCartItems(account.getAid());
        base_order.setId(orderService.findByOutTradeNo(order.getOut_trade_no()).getId());
        recordService.recordOrderItem((long) account.getAid(), base_order.getId(), cartItems);  // 记录订单项
        log.info("用户" + account + "提交订单：" + order);
        cartService.clearCart(account.getAid());  // 清空购物车
        // 发起支付宝支付
        return aliPayService.aliPay(order);
    }

    // ---------- 支付宝同步回跳 ----------
    @GetMapping("/pay/return")
    public String alipayReturn(HttpServletRequest request, Model model) throws Exception {
        Map<String, String[]> params = request.getParameterMap();
        // 1) 把 Map<String,String[]> ➜ Map<String,String>
        Map<String, String> data = params.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue()[0]
                ));

        // 2) 验签
        boolean pass = AlipaySignature.rsaCheckV1(
                data,
                alipayPublicKey,
                StandardCharsets.UTF_8.name(),
                "RSA2"
        );
        if (!pass) {
            return "error/403";   //
        }

        String outTradeNo = data.get("out_trade_no");
        Order order = orderService.findByOutTradeNo(outTradeNo);

        // 3) 如果还没改状态，可以再次确认 / 查询
        if ("UNPAID".equals(order.getPayStatus())) {
            // 防并发：也可以调用 aliPayService.queryTrade(outTradeNo)
            orderService.markPaid(outTradeNo, data.get("trade_no"));
        }

        // 4) 带数据去成功页
        model.addAttribute("order", order);
        return "success";   // resources/templates/success.html
    }

    // ---------- 支付宝服务器端异步通知 ----------
    @PostMapping("/pay/notify")
    @ResponseBody
    public String alipayNotify(HttpServletRequest request) throws Exception {
        Map<String, String[]> params = request.getParameterMap();
        Map<String, String> data = params.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue()[0]
                ));
        boolean pass = AlipaySignature.rsaCheckV1(data, alipayPublicKey,
                StandardCharsets.UTF_8.name(), "RSA2");
        if (!pass) return "failure";

        if ("TRADE_SUCCESS".equals(data.get("trade_status"))) {
            orderService.markPaid(data.get("out_trade_no"), data.get("trade_no"));
        }
        return "success";
    }

}
