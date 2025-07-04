package com.example.controller;

import com.example.entity.Account;
import com.example.entity.CartItem;
import com.example.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CheckoutController {
    @Autowired
    CartService cartService;

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        Account account = (Account) session.getAttribute("Account");

        List<CartItem> cartItems = cartService.getCartItems(account.getAid());
        // 计算订单总价
        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("account", account);
        // 返回结账页面的视图名称
        return "checkout";
    }
}
