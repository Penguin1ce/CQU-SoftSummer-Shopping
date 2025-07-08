package com.example.service;


import com.example.entity.CategoryCount;
import com.example.entity.PageDTO;
import com.example.entity.Product;
import com.example.entity.ProductDetail;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    String getImgUrl(int productId);

    List<Product> getProductList();

    Product getProductUrlByID(int productId);

    //查询product_detail表
    String getDetailById(int productId);

    PageDTO<Product> queryPage(int page, int size, String keyword, Integer categoryId);

    int getProductCount();// 查询商品总数

    void addProduct(Product product);           // 插入商品基本信息

    void addProductDetail(ProductDetail detail); // 插入商品详情

    List<CategoryCount> getProductCountByCategory();// 查询每个分类的商品数量

}
