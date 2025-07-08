package com.example.service.impl;

import com.example.entity.CategoryCount;
import com.example.entity.PageDTO;
import com.example.entity.Product;
import com.example.entity.ProductDetail;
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

    @Override
    public PageDTO<Product> queryPage(int page, int size, String keyword, Integer categoryId) {
        int offset = (page - 1) * size;
        List<Product> list =
                productMapper.pageQuery(keyword, categoryId, size, offset);
        long total = productMapper.count(keyword, categoryId);

        return new PageDTO<>(list, page, size, total);
    }

    @Override
    public int getProductCount() {
        return productMapper.getProductCount();
    }

    @Override
    public void addProduct(Product product) {
        productMapper.insert(product);
    }

    @Override
    public void addProductDetail(ProductDetail detail) {
        productMapper.insertTOproduct_detail(detail);

    }

    @Override
    public List<CategoryCount> getProductCountByCategory() {
        return productMapper.getProductCountByCategory();
    }

}
