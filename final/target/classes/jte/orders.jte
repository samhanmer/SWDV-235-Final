@import gg.jte.Content
@import edu.cwi.User
@import edu.cwi.Order

@param User user
@param java.util.List<Order> orders

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Orders</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

<h1>Orders</h1>

<p>Welcome, ${user.getFirstName()}!</p>

<a href="/logout">Logout</a>

<h2>Your Orders</h2>
<form action="/orders" method="post">
    <button type="submit">Create New Order</button>
</form>

@for(var order : orders)
    <div>
        <p>Order #${order.getId()}</p>
        <p>Total: $${order.getTotalAmount()}</p>
        <a href="/orders/${order.getId()}">View Order</a>
    </div>
@endfor
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>