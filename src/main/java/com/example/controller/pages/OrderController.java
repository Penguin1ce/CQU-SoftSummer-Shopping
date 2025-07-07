package com.example.controller.pages;

import com.example.entity.Account;
import com.example.entity.Order;
import com.example.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public String orderPage(Model model, HttpSession session) {
        // 这里可以添加逻辑来获取订单信息等
        Account account = (Account) session.getAttribute("Account");
        model.addAttribute("orders", orderService.findByAccountId(account.getAid()));
        model.addAttribute("account", account);
        return "orders"; // 返回订单页面的视图名称
    }

    @GetMapping("/orders/detail/{id}")
    public String orderDetail(@PathVariable("id") Long id,
                              HttpSession session,
                              Model model) {
        // 可选权限校验：只让当前登录用户查自己的订单
        Account account = (Account) session.getAttribute("Account");
        if (account == null) return "redirect:/login";
        Order order = orderService.findByAidAndId(account.getAid(), id);

        if (order == null) {
            model.addAttribute("error", "订单不存在");
            return "error"; // 你可以换成统一的错误页面
        }
        order.setPayStatus("已支付");
        model.addAttribute("order", order);
        return "order-detail"; // 对应 order-detail.html 页面
    }
}
