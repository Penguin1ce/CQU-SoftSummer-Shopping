package com.example.controller.pages;

import com.alibaba.fastjson2.JSONObject;
import com.example.entity.Account;
import com.example.entity.WishlistItem;
import com.example.service.CartService;
import com.example.service.UserService;
import com.example.service.WishlistService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/wanted")
@Slf4j
public class WishlistController {
    @Autowired
    WishlistService wishlistService;
    @Autowired
    CartService cartService;
    @Autowired
    UserService userService;


    @GetMapping
    public String page(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());

        if (account == null) return "redirect:/login";

        List<WishlistItem> items = wishlistService.list(account.getAid());
        model.addAttribute("wishlist", items);
        return "wishlist"; // 对应 wishlist.html
    }

    // POST /wanted/add
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> add(@RequestBody Map<String, Integer> payload, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());
        JSONObject response = new JSONObject();
        if (account == null) {
            response.put("success", false);
            response.put("message", "请先登录");
            return response;
        }
        Integer pid = payload.get("id");
        if (pid == null) {
            response.put("success", false);
            response.put("message", "商品ID不能为空");
            return response;
        }
        wishlistService.add(account.getAid(), pid);
        response.put("success", true);
        return response;
    }

    // POST /wishlist/remove?pid=xxx
    @PostMapping("/remove")
    @ResponseBody
    public boolean remove(@RequestParam("pid") int pid, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());
        return account != null && wishlistService.remove(account.getAid(), pid);
    }

    // POST /wanted/move-to-cart?pid=xxx
    @PostMapping("/move-to-cart")
    @ResponseBody
    public Map<String, Object> moveToCart(@RequestBody Map<String, Integer> payload,
                                          @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());
        JSONObject response = new JSONObject();
        // 先添加到购物车，再从心愿单删除
        int pid = payload.get("productId");
        boolean added = cartService.addToCart(account.getAid(), pid, 1);
        if (added) wishlistService.remove(account.getAid(), pid);
        response.put("success", added);
        response.put("pid", pid);
        return response;
    }
}
