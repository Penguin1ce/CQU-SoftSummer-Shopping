package com.example.mapper;

import com.example.entity.CartItem;
import com.example.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CartMapper {
    @Insert("INSERT INTO cart_item(aid, product_id, quantity) " +
            "VALUES(#{aid}, #{productId}, #{quantity}) " +
            "ON DUPLICATE KEY UPDATE quantity = quantity + #{quantity}")
    boolean addToCart(@Param("aid") Integer aid,
                      @Param("productId") Integer productId,
                      @Param("quantity") Integer quantity);

    @Delete("DELETE FROM cart_item WHERE aid = #{aid} AND product_id = #{productId}")
    boolean removeFromCart(@Param("aid") Integer aid,
                           @Param("productId") Integer productId);

    @Update("UPDATE cart_item SET quantity = #{quantity} " +
            "WHERE aid = #{aid} AND product_id = #{productId}")
    boolean updateCartItem(@Param("aid") Integer aid,
                           @Param("productId") Integer productId,
                           @Param("quantity") Integer quantity);

    @Delete("DELETE FROM cart_item WHERE aid = #{aid}")
    boolean clearCart(@Param("aid") Integer aid);

    @Select("""
                SELECT ci.id, ci.aid, ci.product_id, ci.quantity, ci.created_at, ci.updated_at,
                       p.id as p_id, p.sku, p.name, p.description, p.price, p.stock_quantity, p.image_url, p.created_at as p_created_at, p.updated_at as p_updated_at
                FROM cart_item ci
                JOIN product p ON ci.product_id = p.id
                WHERE ci.aid = #{aid}
            """)
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "aid", property = "aid"),
            @Result(column = "product_id", property = "productId"),
            @Result(column = "quantity", property = "quantity"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "updated_at", property = "updatedAt"),
            @Result(property = "product", column = "product_id", javaType = Product.class,
                    one = @One(select = "com.example.mapper.ProductMapper.selectProductById"))
    })
    List<CartItem> getCartItems(@Param("aid") Integer aid);
}
