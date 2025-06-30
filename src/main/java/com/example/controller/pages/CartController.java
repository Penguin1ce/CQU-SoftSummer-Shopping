package com.example.controller.pages;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@Slf4j//购物车
public class CartController {
    CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/cart")
    public String cart(HttpSession session) {
        Account tem = (Account) session.getAttribute("Account");

        return "cart";
    }

    @PostMapping(value = "/cart/add", consumes = "application/json", produces = "application/json")
    @ResponseBody
    public Map<String, Object> addToCart(@RequestBody Map<String, Object> body) {
        int accountId = Integer.parseInt(body.get("aid").toString());
        Integer productId = Integer.valueOf(body.get("id").toString());
        Integer quantity = Integer.valueOf(body.get("quantity").toString());
        Map<String, Object> response = new HashMap<>();
        if (cartService.addToCart(accountId, productId, quantity)) {
            log.info("添加到购物车成功: accountId={}, productId={}, quantity={}", accountId, productId, quantity);
            response.put("success", true);
        } else {
            log.error("添加到购物车失败: accountId={}, productId={}, quantity={}", accountId, productId, quantity);
            response.put("success", false);

        }
        response.put("pid", productId);
        response.put("quantity", quantity);
        return response;
    }

}
