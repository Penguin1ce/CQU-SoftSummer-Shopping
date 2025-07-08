package com.example.controller.pages;

import com.example.entity.Account;
import com.example.entity.Order;
import com.example.entity.OrderProductStats;
import com.example.service.OrderService;
import com.example.service.RecordService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private UserService userService;
    @Autowired
    private RecordService recordService;

    @GetMapping("/orders")
    public String orderPage(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        // 这里可以添加逻辑来获取订单信息等
        Account account = userService.findByEmail(userDetails.getUsername());
        model.addAttribute("orders", orderService.findByAccountId(account.getAid()));
        model.addAttribute("account", account);
        return "orders"; // 返回订单页面的视图名称
    }

    @GetMapping("/orders/detail/{id}")
    public String orderDetail(@PathVariable("id") Long id,
                              @AuthenticationPrincipal UserDetails userDetails,
                              Model model) {
        // 可选权限校验：只让当前登录用户查自己的订单
        Account account = userService.findByEmail(userDetails.getUsername());
        if (account == null) return "redirect:/login";
        Order order = orderService.findByAidAndId(account.getAid(), id);
        //如果权限为ROLE_ADMIN，则可以查看所有订单
        if (order == null && userDetails.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
            order = orderService.findById(id);
        }
        if (order != null) {
            order.setPayStatus("已支付");
        }
        model.addAttribute("order", order);
        List<OrderProductStats> orderProductStats = null;
        if (userDetails.getAuthorities().stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
            orderProductStats = recordService.getOrderProductStatsByOrderId(id); // 管理员可以查看所有订单的商品统计
        } else {
            orderProductStats = recordService.getOrderProductStats((long) account.getAid(), id);
        }
        model.addAttribute("orderProductStats", orderProductStats);
        return "order-detail"; // 对应 order-detail.html 页面
    }
}
