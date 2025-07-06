package com.example.mapper;


import com.example.entity.WishlistItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface WishlistMapper {

    /** 插入：INSERT IGNORE 可以防止重复 */
    @Insert("""
        INSERT IGNORE INTO wishlist_item (aid, product_id)
        VALUES (#{aid}, #{productId})
    """)
    int insert(@Param("aid") int aid,
               @Param("productId") int productId);

    /** 删除 */
    @Delete("""
        DELETE FROM wishlist_item
        WHERE aid = #{aid} AND product_id = #{productId}
    """)
    int delete(@Param("aid") int aid,
               @Param("productId") int productId);

    /** 查询当前用户全部心愿单条目，并连 Product */
    @Select("""
        SELECT w.id           AS w_id,
               w.aid          AS w_aid,
               w.product_id   AS w_pid,
               w.created_at   AS w_created,
               p.*            -- 直接取 Product 全列
        FROM   wishlist_item w
        JOIN   product       p ON w.product_id = p.id
        WHERE  w.aid = #{aid}
        ORDER  BY w.created_at DESC
    """)
    @Results({
        /* WishlistItem 自身字段 */
        @Result(column = "w_id",       property = "id"),
        @Result(column = "w_aid",      property = "aid"),
        @Result(column = "w_pid",      property = "productId"),
        @Result(column = "w_created",  property = "createdAt"),
        /* 嵌套 Product -> property="product.xxx" */
        @Result(column = "id",            property = "product.id"),
        @Result(column = "sku",           property = "product.sku"),
        @Result(column = "name",          property = "product.name"),
        @Result(column = "description",   property = "product.description"),
        @Result(column = "price",         property = "product.price"),
        @Result(column = "stock_quantity",property = "product.stock_quantity"),
        @Result(column = "image_url",     property = "product.image_url"),
        @Result(column = "created_at",    property = "product.created_at"),
        @Result(column = "updated_at",    property = "product.updated_at")
    })
    List<WishlistItem> findByAid(@Param("aid") int aid);
}
