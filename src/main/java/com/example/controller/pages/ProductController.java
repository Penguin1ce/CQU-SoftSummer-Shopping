package com.example.controller.pages;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
//@RequestMapping("/shopping")
public class ProductController {
    @RequestMapping("/product")
    public String product() {
        return "test-all";
    }

    @RequestMapping("/wanted")
    public String wanted() {
        return "wishlist";
    }

    @RequestMapping("/orders")
    public String orders() {
        return "orders";
    }
    @RequestMapping("/profile")
    public String profile() {
        return "profile";
    }
}
