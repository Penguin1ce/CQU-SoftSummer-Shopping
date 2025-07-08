package com.example.mapper;

import com.example.entity.ProductRankDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RankMapper {
    @Select("""
                SELECT  p.id,
                        p.name,
                        SUM(s.quantity) AS soldQty
                FROM    order_product_stats s
                JOIN    product p ON p.id = s.product_id
                WHERE   s.recorded_at >= DATE_SUB(NOW(), INTERVAL 30 DAY)
                GROUP BY p.id
                ORDER BY soldQty DESC
                LIMIT   #{limit}
            """)
    List<ProductRankDTO> topSold30d(@Param("limit") int limit);
}

