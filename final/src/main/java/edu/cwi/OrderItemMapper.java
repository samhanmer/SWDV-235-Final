package edu.cwi;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface OrderItemMapper {
// Gets all items
    @Select("""
        SELECT
            order_item_id AS id,
            order_id AS orderId,
            item_name AS itemName,
            item_description AS itemDescription,
            item_price AS itemPrice,
            quantity,
            total,
            created_at AS createdAt
        FROM order_items
        WHERE order_id = #{orderId}
        ORDER BY created_at
        """)
    List<OrderItem> getOrderItems(int orderId);
// Adds new items
    @Insert("""
        INSERT INTO order_items
            (order_id, item_name, item_description, item_price, quantity, total)
        VALUES
            (#{orderId}, #{itemName}, #{itemDescription}, #{itemPrice}, #{quantity}, #{total})
        """)

    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OrderItem orderItem);
// Would delete- but didn't get it functional
    @Delete("""
        DELETE FROM order_items
        WHERE order_item_id = #{id}
        """)
    void delete(int id);
}