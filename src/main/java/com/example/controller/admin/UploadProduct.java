package com.example.controller.admin;

import com.example.entity.Product;
import com.example.entity.ProductDetail;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class UploadProduct {
    @Autowired
    private ProductService productService;

    @RequestMapping("/products")
    public String manageProducts(Model model) {
        return "add_product";  // 重定向到 dashboard 页面
    }

    @PostMapping("/products/add")
    public String addProduct(
            @RequestParam("sku") String sku,
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("price") BigDecimal price,
            @RequestParam("stock_quantity") Integer stockQuantity,
            @RequestParam("categoryId") Integer categoryId,
            @RequestParam("detail") String detail,
            @RequestParam("image") MultipartFile image,
            HttpServletRequest request
    ) throws IOException {

        // 1. 生成重命名后的文件名
        String ext = image.getOriginalFilename().substring(image.getOriginalFilename().lastIndexOf("."));
        String filename = UUID.randomUUID() + ext;

        // 2. 保存图片到服务器
        String savePath = "/Users/firefly/Developer/code/java/BookManage/shopping/src/main/resources/static/picture";
        System.out.println("图片保存路径: " + savePath);
        File dir = new File(savePath);
        if (!dir.exists()) dir.mkdirs();
        File dest = new File(dir, filename);
        image.transferTo(dest);

        // 3. 构造 product 对象
        Product product = new Product();
        product.setSku(sku);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock_quantity(stockQuantity);
        product.setCategoryId(categoryId);
        product.setImage_url(filename);

        // 4. 插入 product，返回 ID
        productService.addProduct(product); // product.getId() 现在可用

        // 5. 插入 product_detail
        ProductDetail pd = new ProductDetail();
        pd.setProductId(product.getId());
        pd.setDetail(detail);
        productService.addProductDetail(pd);

        return "redirect:/product"; // 重定向到商品列表
    }
}
