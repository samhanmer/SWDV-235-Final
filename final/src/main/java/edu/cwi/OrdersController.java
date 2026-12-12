package edu.cwi;

import io.javalin.http.Context;
import java.math.BigDecimal;
import org.apache.ibatis.session.SqlSession;

public class OrdersController { // Not super different from our examples in class

    public static void getOrders(Context ctx) {
        Integer userId = ctx.cookieStore().get("user-id");

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper userMapper = session.getMapper(UserMapper.class);
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            User user = userMapper.getById(userId);
            var orders = orderMapper.getUserOrders(user.getId());
            ctx.render("jte/orders.jte", java.util.Map.of("user", user, "orders", orders));
        }
    }

    public static void createOrder(Context ctx) {
        Integer userId = ctx.cookieStore().get("user-id");

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(BigDecimal.ZERO);

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            orderMapper.insert(order);
            session.commit();
            ctx.redirect("/orders/" + order.getId());
        }
    }

    public static void getOrder(Context ctx) {
        int orderId = Integer.parseInt(ctx.pathParam("id"));

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            OrderItemMapper orderItemMapper = session.getMapper(OrderItemMapper.class);

            Order order = orderMapper.getOrder(orderId);
            var items = orderItemMapper.getOrderItems(orderId);
            ctx.render("jte/order.jte", java.util.Map.of("order", order,"items", items));
        }
    }
    public static void createOrderItem(Context ctx) { // Creates new item
        int orderId = Integer.parseInt(ctx.pathParam("id"));

        OrderItem item = new OrderItem();
        item.setOrderId(orderId);
        item.setItemName(ctx.formParam("itemName"));
        item.setItemDescription(ctx.formParam("itemDescription"));
        item.setItemPrice(new java.math.BigDecimal(ctx.formParam("itemPrice")));
        item.setQuantity(Integer.parseInt(ctx.formParam("quantity")));

        // Gets the total using price * quantity
        java.math.BigDecimal total = item.getItemPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity()));

        item.setTotal(total);

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            OrderItemMapper orderItemMapper = session.getMapper(OrderItemMapper.class);
            orderItemMapper.insert(item);
            session.commit();
            ctx.redirect("/orders/" + orderId);
        }
    }
    // I tried to establish a delete here, but I struggled to get it to function.
}