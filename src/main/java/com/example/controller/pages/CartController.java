package com.example.controller.pages;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j//购物车
public class CartController {
    @RequestMapping("/cart")
    public String cart() {
        return "cart";
    }
}
