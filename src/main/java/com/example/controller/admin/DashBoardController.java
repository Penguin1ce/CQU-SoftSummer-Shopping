package com.example.controller.admin;

import com.example.entity.CategoryCount;
import com.example.entity.ProductRankDTO;
import com.example.service.OrderService;
import com.example.service.ProductService;
import com.example.service.RankService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;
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
    @Autowired
    private RankService rankService;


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
        //实现每个分类的商品数量统计
        List<CategoryCount> stats = productService.getProductCountByCategory();
        // 分类名
        List<String> categoryNames = stats.stream()
                .map(CategoryCount::getCategoryName)
                .toList();

        // 商品数量
        List<Integer> productCounts = stats.stream()
                .map(CategoryCount::getProductCount)
                .toList();

        // 实现30天内销量前10的商品
        List<ProductRankDTO> topSoldProducts = rankService.topSold(10);
        model.addAttribute("categoryStats", stats);
        model.addAttribute("categoryNames", categoryNames);
        model.addAttribute("productCounts", productCounts);
        model.addAttribute("topSoldProducts", topSoldProducts);
        model.addAttribute("labels", revenue.keySet());
        model.addAttribute("values", revenue.values());
        model.addAttribute("orderValues", orderCount.values());

        return "statistics";
    }
}
