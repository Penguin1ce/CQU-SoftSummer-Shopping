package com.example.controller.pages;


import com.example.entity.Account;
import com.example.entity.CategoryV0;
import com.example.entity.PageDTO;
import com.example.entity.Product;
import com.example.service.CategoryService;
import com.example.service.ProductService;
import com.example.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
    CategoryService categoryService;
    @Autowired
    UserService userService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /* ---------- 列表页（分页 + 搜索 + 分类） ---------- */
    @RequestMapping("/product")
    public String productList(
            @RequestParam(defaultValue = "1") int page,            // ★
            @RequestParam(defaultValue = "12") int size,           // ★
            @RequestParam(required = false) String keyword,        // ★
            @RequestParam(required = false) Integer categoryId,    // ★
            Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Account acct = userService.findByEmail(userDetails.getUsername());
        PageDTO<Product> pageDTO =
                productService.queryPage(page, size, keyword, categoryId); // ★
        List<CategoryV0> categories = categoryService.list();
        model.addAttribute("page", pageDTO);                      // ★
        model.addAttribute("keyword", keyword);                   // ★
        model.addAttribute("categoryId", categoryId);             // ★
        model.addAttribute("categories", categories);
        model.addAttribute("account", acct);
        model.addAttribute("categories", categories);
        return "test-all";
    }

    @RequestMapping("/product/{id}")
    public String product(@PathVariable int id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Product product = productService.getProductUrlByID(id);
        String detail = productService.getDetailById(id);
        Account tep = (Account) userService.findByEmail(userDetails.getUsername());
        model.addAttribute("product", product);
        model.addAttribute("detail", detail);
        model.addAttribute("account", tep);
        return "product-single";
    }


}
