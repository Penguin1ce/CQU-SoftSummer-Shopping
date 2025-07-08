package com.example.controller;

import com.example.entity.Account;
import com.example.entity.CartItem;
import com.example.entity.OrderShipping;
import com.example.service.CartService;
import com.example.service.OrderShippingService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class CheckoutController {
    @Autowired
    CartService cartService;

    @Autowired
    OrderShippingService orderShippingService;

    @Autowired
    UserService userService;

    @GetMapping("/checkout")
    public String checkout(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());

        List<CartItem> cartItems = cartService.getCartItems(account.getAid());
        // 计算订单总价
        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("account", account);
        //需要填入地址信息address
        OrderShipping orderShipping = orderShippingService.findByAid((long) account.getAid());
        if (orderShipping == null) {
            orderShipping = new OrderShipping();
            orderShipping.setAid(account.getAid());
        }
        model.addAttribute("orderShipping", orderShipping);
        // 返回结账页面的视图名称
        return "checkout";
    }
}
