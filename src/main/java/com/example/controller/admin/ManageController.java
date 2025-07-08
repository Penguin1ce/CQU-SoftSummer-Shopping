package com.example.controller.admin;

import com.example.entity.Order;
import com.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class ManageController {
    @Autowired
    private OrderService orderService;


    @RequestMapping("/products")
    public String manageProducts(Model model) {


        return "redirect:dashboard";  // 重定向到 dashboard 页面
    }

    @RequestMapping("/orders")
    public String manageOrders(Model model) {
        model.addAttribute("orders", orderService.findAllOrders());
        return "ordersneedtoShipping";  // 返回 Thymeleaf 模板路径
    }

    @GetMapping("/ship")
    public String manageOrderShipping(@RequestParam("id") Long id, Model model) {
        // 根据订单ID查询订单
        Order order = orderService.findById(id);
        if (order == null) {
            model.addAttribute("error", "未找到该订单");
            return "error"; // 跳转到错误页面（可自定义）
        }
        // 将订单信息传给页面
        model.addAttribute("order", order);
        return "ordershippingdetail";  // 展示物流详情的 Thymeleaf 页面
    }

    @PostMapping("/doShip")
    public String doShip(@RequestParam("id") Long id,
                         @RequestParam("trackingNumber") String trackingNumber) {
        // 调用服务更新物流单号
        orderService.updateTrackingNumber(id, trackingNumber);

        // 重定向回订单列表页面
        return "redirect:/admin/orders";
    }
}
