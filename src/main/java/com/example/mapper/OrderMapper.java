package com.example.mapper;


import com.example.entity.Order;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper       // or @Repository
public interface OrderMapper {

    // 新建订单
    @Insert("""
                INSERT INTO order_info
                  (out_trade_no, aid, subject, total_amount, description,
                   timeout_express, product_code, pay_status,
                   receiver_name, receiver_addr, receiver_phone, receiver_email)
                VALUES
                  (#{outTradeNo}, #{aid}, #{subject}, #{totalAmount}, #{description},
                   #{timeoutExpress}, #{productCode}, #{payStatus},
                   #{receiverName}, #{receiverAddr}, #{receiverPhone}, #{receiverEmail})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    // 按商户订单号查询
    @Select("""
              SELECT
                id, out_trade_no, aid, subject, total_amount,
                description, timeout_express, product_code, pay_status,
                alipay_trade_no, created_at, paid_at,receiver_addr,receiver_email,receiver_name,receiver_phone
              FROM order_info
              WHERE out_trade_no = #{outTradeNo}
              LIMIT 1
            """)
    @Results(id = "OrderMap", value = {
            @Result(column = "out_trade_no", property = "outTradeNo"),
            @Result(column = "total_amount", property = "totalAmount"),
            @Result(column = "timeout_express", property = "timeoutExpress"),
            @Result(column = "product_code", property = "productCode"),
            @Result(column = "pay_status", property = "payStatus"),
            @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "paid_at", property = "paidAt"),
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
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

    @Select("SELECT * FROM order_info WHERE aid = #{accountId} AND pay_status = 'PAID' ORDER BY created_at DESC")
    @Results({
            @Result(column = "out_trade_no", property = "outTradeNo"),
            @Result(column = "total_amount", property = "totalAmount"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "paid_at", property = "paidAt"),
            @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
            @Result(column = "tracking_number", property = "trackingNumber"),
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
    })
    List<Order> findByAccountId(@Param("accountId") Integer accountId);

    @Select("SELECT * FROM order_info WHERE id = #{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "out_trade_no", property = "outTradeNo"),
            @Result(column = "total_amount", property = "totalAmount"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "paid_at", property = "paidAt"),
            @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
            @Result(column = "tracking_number", property = "trackingNumber"),
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
    })
    Order findById(@Param("id") Long id);

    @Select("SELECT * FROM order_info WHERE aid = #{aid} AND id = #{id}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "out_trade_no", property = "outTradeNo"),
            @Result(column = "total_amount", property = "totalAmount"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "paid_at", property = "paidAt"),
            @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
            @Result(column = "tracking_number", property = "trackingNumber"),
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
    })
    Order findByAidandid(@Param("aid") Integer aid, @Param("id") Long id); // 新增方法，根据用户ID和订单ID查询订单

    @Select("SELECT COUNT(*) FROM order_info")
    int getCount(); // 查询订单总数

    @Select("SELECT COUNT(*) FROM order_info WHERE tracking_number IS NULL AND pay_status = 'PAID' AND created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY)")
    int getAllUnshippedCount(); // 查询未发货的订单总数，假设未发货的订单是指没有填写物流单号且支付状态为已支付的订单

    @Select("""
                SELECT IFNULL(SUM(total_amount), 0)
                FROM order_info
                WHERE pay_status = 'PAID'
                  AND DATE(paid_at) = CURDATE()
            """)
    BigDecimal getTodayRevenue(); // 今日收入

    @Select("""
                SELECT DATE(paid_at) AS date, IFNULL(SUM(total_amount), 0) AS total
                FROM order_info
                WHERE pay_status = 'PAID'
                  AND DATE(paid_at) >= CURDATE() - INTERVAL 4 DAY
                GROUP BY DATE(paid_at)
                ORDER BY DATE(paid_at)
            """)
    @MapKey("date")
    List<Map<String, Object>> getLast5DaysRevenue();//获得前5日的营收

    @Select("""
                SELECT DATE(paid_at) AS date, COUNT(*) AS count
                FROM order_info
                WHERE pay_status = 'PAID'
                  AND DATE(paid_at) >= CURDATE() - INTERVAL 4 DAY
                GROUP BY DATE(paid_at)
                ORDER BY DATE(paid_at)
            """)
    List<Map<String, Object>> getLast5DaysOrderCount();//获得前5日的订单数量

    @Select("SELECT * FROM order_info WHERE order_info.pay_status = 'PAID' ORDER BY created_at DESC")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "out_trade_no", property = "outTradeNo"),
            @Result(column = "aid", property = "aid"),
            @Result(column = "subject", property = "subject"),
            @Result(column = "total_amount", property = "totalAmount"),
            @Result(column = "description", property = "description"),
            @Result(column = "timeout_express", property = "timeoutExpress"),
            @Result(column = "product_code", property = "productCode"),
            @Result(column = "pay_status", property = "payStatus"),
            @Result(column = "alipay_trade_no", property = "alipayTradeNo"),
            @Result(column = "created_at", property = "createdAt"),
            @Result(column = "paid_at", property = "paidAt"),
            @Result(column = "receiver_name", property = "receiverName"),
            @Result(column = "receiver_addr", property = "receiverAddr"),
            @Result(column = "receiver_phone", property = "receiverPhone"),
            @Result(column = "receiver_email", property = "receiverEmail"),
            @Result(column = "tracking_number", property = "trackingNumber")
    })
    List<Order> findAllOrders();// 查询所有订单，按创建时间降序排列

    @Update("UPDATE order_info SET tracking_number = #{trackingNumber} WHERE id = #{id}")
    int updateTrackingNumber(@Param("id") Long id, @Param("trackingNumber") String trackingNumber); // 更新物流单号

    @Select("SELECT * FROM order_info WHERE out_trade_no = #{outTradeNo}")
    Order findByOutTradeNo(String outTradeNo);
}

