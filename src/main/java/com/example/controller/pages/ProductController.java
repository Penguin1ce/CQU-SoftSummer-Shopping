package com.example.controller.pages;

import com.example.entity.Account;
import com.example.entity.Product;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Slf4j
@Controller
public class ProductController {
    ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @RequestMapping("/product")
    public String product(@RequestParam(required = false) Long productId, Model model, HttpSession session) {
        if (productId == null) {
            List<Product> productList = productService.getProductList();
            model.addAttribute("products", productList);
            Account tep = (Account) session.getAttribute("Account");
            model.addAttribute("account", tep);
            return "test-all";
        }
        return "test-all";
    }

    @RequestMapping("/product/{id}")
    public String product(@PathVariable int id, Model model, HttpSession session) {
        Product product = productService.getProductUrlByID(id);
        String detail = productService.getDetailById(id);
        System.out.println(product);
        Account tep = (Account) session.getAttribute("Account");
        model.addAttribute("product", product);
        model.addAttribute("detail", detail);
        model.addAttribute("account", tep);
        return "product-single";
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
