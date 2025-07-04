package com.example.mapper;


import com.example.entity.Order;
import org.apache.ibatis.annotations.*;

@Mapper       // or @Repository
public interface OrderMapper {

    // 新建订单
    @Insert("""
      INSERT INTO order_info
        (out_trade_no, aid, subject, total_amount, description,
         timeout_express, product_code, pay_status)
      VALUES
        (#{outTradeNo}, #{aid}, #{subject}, #{totalAmount},
         #{description}, #{timeoutExpress}, #{productCode}, #{payStatus})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    // 按商户订单号查询
    @Select("""
      SELECT
        id, out_trade_no, aid, subject, total_amount,
        description, timeout_express, product_code, pay_status,
        alipay_trade_no, created_at, paid_at
      FROM order_info
      WHERE out_trade_no = #{outTradeNo}
      LIMIT 1
    """)
    @Results(id = "OrderMap", value = {
        @Result(column = "out_trade_no", property = "outTradeNo"),
        @Result(column = "total_amount", property = "totalAmount"),
        @Result(column = "timeout_express", property = "timeoutExpress"),
        @Result(column = "product_code", property = "productCode"),
        @Result(column = "pay_status",   property = "payStatus"),
        @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
        @Result(column = "created_at",   property = "createdAt"),
        @Result(column = "paid_at",      property = "paidAt")
    })
    Order selectByOutTradeNo(String outTradeNo);

    // 标记已支付（乐观幂等）
    @Update("""
      UPDATE order_info
      SET pay_status      = 'PAID',
          alipay_trade_no = #{alipayTradeNo},
          paid_at         = NOW()
      WHERE out_trade_no  = #{outTradeNo}
        AND pay_status    = 'UNPAID'
    """)
    int markPaid(@Param("outTradeNo") String outTradeNo,
                 @Param("alipayTradeNo") String alipayTradeNo);
}

