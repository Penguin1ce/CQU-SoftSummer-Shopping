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
    public String getImgUrl(int productId) {
        return productMapper.getUrlById(productId);
    }

    @Override
    public List<Product> getProductList() {
        return productMapper.getProductList();
    }


    @Override
    public Product getProductUrlByID(int productId) {
        return productMapper.getProductById(productId);
    }

    @Override
    public String getDetailById(int productId) {
        return productMapper.getDetailById(productId);
    }
}
