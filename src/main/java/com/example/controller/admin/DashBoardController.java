package com.example.controller.admin;

import com.example.service.OrderService;
import com.example.service.ProductService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.Map;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class DashBoardController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private ProductService productService;
    @Autowired
    private UserService userService;


    @RequestMapping("/dashboard")
    public String dashboard() {
        return "redirect:statistics";  // 返回 Thymeleaf 模板路径
    }

    @RequestMapping("/statistics")
    public String statistics(Model model) {
        // 添加一些统计数据到模型中
        int totalOrders = orderService.getCount();
        int totalUnshippedOrders = orderService.getAllUnshippedCount();
        int totalProducts = productService.getProductCount();
        int totalUsers = userService.getNumberOfUsers();
        BigDecimal todayIncome = orderService.getTodayIncome(); //getTodayIncome 返回 BigDecimal
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("totalUnshippedOrders", totalUnshippedOrders);
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalUsers", totalUsers);
        //实现5日的收入折线图
        Map<String, BigDecimal> revenue = orderService.getLast5DaysRevenue();
        Map<String, Integer> orderCount = orderService.getLast5DaysOrderCount();
        System.out.println(orderCount);
        System.out.println(revenue);
        model.addAttribute("labels", revenue.keySet());
        model.addAttribute("values", revenue.values());
        model.addAttribute("orderValues", orderCount.values());

        return "statistics";
    }
}
