package gg.jte.generated.ondemand.jte;
import gg.jte.Content;
import edu.cwi.User;
import edu.cwi.Order;
@SuppressWarnings("unchecked")
public final class JteordersGenerated {
	public static final String JTE_NAME = "jte/orders.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,19,19,19,19,28,28,30,30,30,31,31,31,32,32,32,32,34,34,37,37,37,4,5,5,5,5};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, User user, java.util.List<Order> orders) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n    <title>Orders</title>\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB\" crossorigin=\"anonymous\">\r\n</head>\r\n<body>\r\n\r\n<h1>Orders</h1>\r\n\r\n<p>Welcome, ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</p>\r\n\r\n<a href=\"/logout\">Logout</a>\r\n\r\n<h2>Your Orders</h2>\r\n<form action=\"/orders\" method=\"post\">\r\n    <button type=\"submit\">Create New Order</button>\r\n</form>\r\n\r\n");
		for (var order : orders) {
			jteOutput.writeContent("\r\n    <div>\r\n        <p>Order #");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(order.getId());
			jteOutput.writeContent("</p>\r\n        <p>Total: $");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(order.getTotalAmount());
			jteOutput.writeContent("</p>\r\n        <a href=\"/orders/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(order.getId());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\">View Order</a>\r\n    </div>\r\n");
		}
		jteOutput.writeContent("\r\n<script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js\" integrity=\"sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI\" crossorigin=\"anonymous\"></script>\r\n</body>\r\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		User user = (User)params.get("user");
		java.util.List<Order> orders = (java.util.List<Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
