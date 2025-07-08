package com.example.mapper;

import com.example.entity.OrderProductStats;
import org.apache.ibatis.annotations.*;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Mapper
public interface RecordOrderMapper {
    @Insert("""
                INSERT INTO order_product_stats (aid, order_id, product_id, quantity, price, recorded_at)
                VALUES (#{aid}, #{orderId}, #{productId}, #{quantity}, #{price}, #{recordedAt})
            """)
    void insert(OrderProductStats stats);

    @Select("SELECT * FROM order_product_stats WHERE aid = #{aid} AND order_id = #{orderId}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "aid", property = "aid"),
            @Result(column = "order_id", property = "orderId"),
            @Result(column = "product_id", property = "productId"),
            @Result(column = "quantity", property = "quantity"),
            @Result(column = "price", property = "price"),
            @Result(column = "recorded_at", property = "recordedAt"),
            @Result(column = "product_id", property = "product", one = @One(select = "com.example.mapper.ProductMapper.selectProductById"))
    })
    List<OrderProductStats> getOrderProductStats(Long aid, Long orderId);

    @Select("SELECT * FROM order_product_stats WHERE order_id = #{orderId} ")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "aid", property = "aid"),
            @Result(column = "order_id", property = "orderId"),
            @Result(column = "product_id", property = "productId"),
            @Result(column = "quantity", property = "quantity"),
            @Result(column = "price", property = "price"),
            @Result(column = "recorded_at", property = "recordedAt"),
            @Result(column = "product_id", property = "product", one = @One(select = "com.example.mapper.ProductMapper.selectProductById"))
    })
    List<OrderProductStats> getOrderProductStatsByOrderId(Long orderId);
}
