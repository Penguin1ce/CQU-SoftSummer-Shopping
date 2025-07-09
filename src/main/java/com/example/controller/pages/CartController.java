package com.example.controller.pages;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.entity.CartItem;
import com.example.service.CartService;
import com.example.service.LoginService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@Slf4j//购物车
public class CartController {
    CartService cartService;

    @Autowired
    UserService userService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/cart")
    public String cart(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());

        List<CartItem> cartItems = cartService.getCartItems(account.getAid());
        // 计算总价
        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("account", account);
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

    @PostMapping("/cart/update")
    @ResponseBody
    public Map<String, Object> updateCartItem(@RequestBody Map<String, Object> payload) {
        JSONObject response = new JSONObject();

        try {
            Integer aid = Integer.valueOf(payload.get("aid").toString());
            Integer productId = Integer.valueOf(payload.get("id").toString());
            Integer quantity = Integer.valueOf(payload.get("quantity").toString());

            boolean success = cartService.updateCartItem(aid, productId, quantity);

            if (success) {
                response.put("success", true);
            } else {
                response.put("success", false);
                response.put("message", "更新失败，请检查商品是否存在");
            }

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "参数错误或服务器异常");
        }

        return response;
    }

    @PostMapping("/cart/remove")
    @ResponseBody
    public Map<String, Object> removeFromCart(@RequestBody Map<String, Object> payload) {
        JSONObject response = new JSONObject();

        try {
            Integer aid = Integer.valueOf(payload.get("aid").toString());
            Integer productId = Integer.valueOf(payload.get("id").toString());

            boolean success = cartService.removeFromCart(aid, productId);

            if (success) {
                response.put("success", true);
            } else {
                response.put("success", false);
                response.put("message", "删除失败，请检查商品是否存在");
            }

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "参数错误或服务器异常");
        }

        return response;
    }

    @RequestMapping("/ai")
    public String ai() {
        return "ai";
    }
}
