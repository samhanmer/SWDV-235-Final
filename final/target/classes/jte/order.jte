@import gg.jte.Content
@import edu.cwi.Order
@import edu.cwi.OrderItem

@param edu.cwi.Order order
@param java.util.List<edu.cwi.OrderItem> items

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

<h1>Order #${order.getId()}</h1>

<p>Total: $${order.getTotalAmount()}</p>

<a href="/orders">Back to Orders</a>

<h2>Order Items</h2>
<h3>Add Item</h3>

<form action="/orders/${order.getId()}" method="post">

    <label>Item Name:</label>
    <input type="text" name="itemName" required>
    <br><br>

    <label>Description:</label>
    <input type="text" name="itemDescription">
    <br><br>

    <label>Price:</label>
    <input type="number" name="itemPrice" step="0.01" required>
    <br><br>

    <label>Quantity:</label>
    <input type="number" name="quantity" min="1" value="1" required>
    <br><br>

    <button type="submit">Add Item</button>

</form>

@for(var item : items)
    <div>
        <p>${item.getItemName()}</p>
        <p>Price: $${item.getItemPrice()}</p>
        <p>Quantity: ${item.getQuantity()}</p>
        <p>Total: $${item.getTotal()}</p>

        <form action="/orders/items/${item.getId()}" method="post">
            <input type="hidden" name="orderId" value="${order.getId()}">
            <button type="submit">Delete</button>
        </form>
    </div>
@endfor
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>