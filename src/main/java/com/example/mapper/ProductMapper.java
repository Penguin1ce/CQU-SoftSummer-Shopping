package com.example.mapper;

import com.example.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("select * from product where id = #{productId}")
    Product getProductById(String productId);

    @Select("select url from product_image where id = #{productId}")
    String getUrlById(String productId);

    @Select("select * from product")
    List<Product> getProductList();
}
