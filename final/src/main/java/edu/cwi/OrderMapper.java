package edu.cwi;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface OrderMapper {
// Gets all user orders for a user
    @Select("""
        SELECT
            order_id AS id,
            user_id AS userId,
            order_date AS orderDate,
            total_amount AS totalAmount
        FROM orders
        WHERE user_id = #{userId}
        ORDER BY order_date DESC
        """)
    List<Order> getUserOrders(int userId);
// Creates a new order
    @Insert("""
        INSERT INTO orders (user_id, total_amount)
        VALUES (#{userId}, #{totalAmount})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Select("""
        SELECT
            order_id AS id,
            user_id AS userId,
            order_date AS orderDate,
            total_amount AS totalAmount
        FROM orders
        WHERE order_id = #{id}
        """)
    Order getOrder(int id);
    @Update("""
    UPDATE orders
    SET total_amount = #{totalAmount}
    WHERE order_id = #{id}
    """)
    void updateTotal(Order order);
}
