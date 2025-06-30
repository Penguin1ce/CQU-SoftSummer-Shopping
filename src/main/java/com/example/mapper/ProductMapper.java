package com.example.mapper;

import com.example.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("select * from product where id = #{productId}")
    Product getProductById(int productId);

    @Select("select image_url from product where id = #{productId}")
    String getUrlById(int productId);


    /**
     * 查询所有产品（含 imageUrl）
     */
    @Select("""
            SELECT
              id,
              sku,
              name,
              description,
              price,
              stock_quantity,
              image_url,
              created_at,
              updated_at
            FROM product
            """)
    List<Product> getProductList();

    @Select("select detail from product_detail where product_id = #{productId}")
    String getDetailById(int productId);

    @Select("SELECT * FROM product WHERE id = #{id}")
    Product selectProductById(@Param("id") int id);

}
