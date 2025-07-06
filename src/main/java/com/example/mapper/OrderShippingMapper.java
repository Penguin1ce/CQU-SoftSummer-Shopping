package com.example.mapper;

import com.example.entity.OrderShipping;
import org.apache.ibatis.annotations.*;

@Mapper
public interface OrderShippingMapper {

    @Select("SELECT * FROM order_shipping WHERE id = #{id}")
    OrderShipping findById(@Param("id") Long id);

    @Select("SELECT * FROM order_shipping WHERE aid = #{aid}")
    @Results({
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
            @Result(column = "receiver_company", property = "receiverCompany"),
            @Result(column = "receiver_postcode", property = "receiverPostcode"),
            @Result(column = "created_at", property = "createdAt")
    })
    OrderShipping findByAid(@Param("aid") Long aid);

    @Update("""
                UPDATE order_shipping
                SET receiver_name = #{receiverName},
                    receiver_addr = #{receiverAddr},
                    receiver_phone = #{receiverPhone},
                    receiver_email = #{receiverEmail}
                WHERE id = #{id}
            """)
    int update(OrderShipping orderShipping);

    @Update("""
                UPDATE order_shipping
                SET receiver_name     = #{receiverName},
                    receiver_addr     = #{receiverAddr},
                    receiver_phone    = #{receiverPhone},
                    receiver_email    = #{receiverEmail},
                    receiver_company  = #{receiverCompany},
                    receiver_postcode = #{receiverPostcode}
                WHERE aid = #{aid}
            """)
    int updateByAid(OrderShipping shipping);


    // 可选：插入（首次没有记录时用）
    @Insert("""
                INSERT INTO order_shipping (
                    aid, receiver_name, receiver_addr, receiver_phone,
                    receiver_email, receiver_company, receiver_postcode
                ) VALUES (
                    #{aid}, #{receiverName}, #{receiverAddr}, #{receiverPhone},
                    #{receiverEmail}, #{receiverCompany}, #{receiverPostcode}
                )
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OrderShipping shipping);
}
