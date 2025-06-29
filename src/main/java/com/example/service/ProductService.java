package com.example.service;


import com.example.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    String getImgUrl(String productId);
    Product getProductById(String productId);
    List<Product> getProductList();
}
