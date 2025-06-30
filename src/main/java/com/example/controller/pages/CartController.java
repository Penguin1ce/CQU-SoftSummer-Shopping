package com.example.controller.pages;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Slf4j//购物车
public class CartController {
    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    // 处理添加到购物车表单提交
    @PostMapping("/cart/add")
    public String addToCart(@RequestParam("productId") Long productId,
                            @RequestParam("quantity") Integer quantity,
                            HttpSession session) {

        System.out.println("添加到购物车: productId=" + productId + ", quantity=" + quantity);

        return "redirect:/cart"; // 添加后跳转到购物车页面
    }
}
