package com.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
public class HomeController {

    @RequestMapping("/home")
    public String home() {
        return "home";
    }

//    @RequestMapping("/wanted")
//    public String wanted() {
//        return "wishlist";
//    }

//    @RequestMapping("/orders")
//    public String orders() {
//        return "orders";
//    }

    @RequestMapping("/profile")
    public String profile() {
        return "profile";
    }
}
