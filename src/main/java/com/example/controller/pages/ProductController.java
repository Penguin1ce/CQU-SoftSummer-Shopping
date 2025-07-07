package com.example.controller.pages;

import com.example.entity.Account;
import com.example.entity.CategoryV0;
import com.example.entity.PageDTO;
import com.example.entity.Product;
import com.example.service.CategoryService;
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
    CategoryService categoryService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @RequestMapping("/productt")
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

    /* ---------- 列表页（分页 + 搜索 + 分类） ---------- */
    @RequestMapping("/product")
    public String productList(
            @RequestParam(defaultValue = "1") int page,            // ★
            @RequestParam(defaultValue = "12") int size,           // ★
            @RequestParam(required = false) String keyword,        // ★
            @RequestParam(required = false) Integer categoryId,    // ★
            Model model, HttpSession session) {

        PageDTO<Product> pageDTO =
                productService.queryPage(page, size, keyword, categoryId); // ★
        List<CategoryV0> categories = categoryService.list();
        model.addAttribute("page", pageDTO);                      // ★
        model.addAttribute("keyword", keyword);                   // ★
        model.addAttribute("categoryId", categoryId);             // ★
        model.addAttribute("categories", categories);
        model.addAttribute("account", (Account) session.getAttribute("Account"));
        model.addAttribute("categories", categories);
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


}
