package com.example.mapper;

import com.example.entity.CategoryCount;
import com.example.entity.Product;
import com.example.entity.ProductDetail;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Insert("""
                INSERT INTO product (sku, name, description, price, stock_quantity, image_url, category_id)
                VALUES (#{sku}, #{name}, #{description}, #{price}, #{stock_quantity}, #{image_url}, #{categoryId})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);

    @Insert("""
                INSERT INTO product_detail (product_id, detail)
                VALUES (#{productId}, #{detail})
            """)
    void insertTOproduct_detail(ProductDetail detail);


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

    @Select("""
                <script>
                SELECT id, sku, name, description, price, stock_quantity,
                       image_url, category_id, created_at, updated_at
                  FROM product
                <where>
                    <if test='keyword != null and keyword != ""'>
                        AND name LIKE CONCAT('%', #{keyword}, '%')
                    </if>
                    <if test='categoryId != null'>
                        AND category_id = #{categoryId}
                    </if>
                </where>
                ORDER BY id DESC
                LIMIT #{size} OFFSET #{offset}
                </script>
            """)
    List<Product> pageQuery(@Param("keyword") String keyword,
                            @Param("categoryId") Integer categoryId,
                            @Param("size") int size,
                            @Param("offset") int offset);

    @Select("""
                <script>
                SELECT COUNT(*) FROM product
                <where>
                    <if test='keyword != null and keyword != ""'>
                        AND name LIKE CONCAT('%', #{keyword}, '%')
                    </if>
                    <if test='categoryId != null'>
                        AND category_id = #{categoryId}
                    </if>
                </where>
                </script>
            """)
    long count(@Param("keyword") String keyword,
               @Param("categoryId") Integer categoryId);

    @Select("SELECT COUNT(*) FROM product")
    int getProductCount(); // 查询商品总数

    @Select("""
                SELECT c.name AS categoryName, COUNT(p.id) AS productCount
                FROM category c
                LEFT JOIN product p ON c.id = p.category_id
                GROUP BY c.id, c.name
                ORDER BY c.id
            """)
    List<CategoryCount> getProductCountByCategory();
}
