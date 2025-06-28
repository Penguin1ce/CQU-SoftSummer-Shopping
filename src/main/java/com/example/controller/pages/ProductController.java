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
        return "all-product";
    }
}
