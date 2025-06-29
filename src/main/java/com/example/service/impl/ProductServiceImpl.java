package com.example.service.impl;

import com.example.entity.Product;
import com.example.mapper.ProductMapper;
import com.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public String getImgUrl(String productId) {
        return productMapper.getUrlById(productId);
    }

    @Override
    public Product getProductById(String productId) {
        return productMapper.getProductById(productId);
    }

    @Override
    public List<Product> getProductList() {
        return productMapper.getProductList();
    }
}
