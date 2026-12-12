package gg.jte.generated.ondemand.jte;
import gg.jte.Content;
import edu.cwi.Order;
import edu.cwi.OrderItem;
@SuppressWarnings("unchecked")
public final class JteorderGenerated {
	public static final String JTE_NAME = "jte/order.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,17,17,17,17,19,19,19,26,26,26,26,48,48,50,50,50,51,51,51,52,52,52,53,53,53,55,55,55,55,56,56,56,56,56,56,56,56,56,60,60,63,63,63,4,5,5,5,5};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.Order order, java.util.List<edu.cwi.OrderItem> items) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n    <title>Order</title>\r\n    <link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB\" crossorigin=\"anonymous\">\r\n</head>\r\n<body>\r\n\r\n<h1>Order #");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(order.getId());
		jteOutput.writeContent("</h1>\r\n\r\n<p>Total: $");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getTotalAmount());
		jteOutput.writeContent("</p>\r\n\r\n<a href=\"/orders\">Back to Orders</a>\r\n\r\n<h2>Order Items</h2>\r\n<h3>Add Item</h3>\r\n\r\n<form action=\"/orders/");
		jteOutput.setContext("form", "action");
		jteOutput.writeUserContent(order.getId());
		jteOutput.setContext("form", null);
		jteOutput.writeContent("\" method=\"post\">\r\n\r\n    <label>Item Name:</label>\r\n    <input type=\"text\" name=\"itemName\" required>\r\n    <br><br>\r\n\r\n    <label>Description:</label>\r\n    <input type=\"text\" name=\"itemDescription\">\r\n    <br><br>\r\n\r\n    <label>Price:</label>\r\n    <input type=\"number\" name=\"itemPrice\" step=\"0.01\" required>\r\n    <br><br>\r\n\r\n    <label>Quantity:</label>\r\n    <input type=\"number\" name=\"quantity\" min=\"1\" value=\"1\" required>\r\n    <br><br>\r\n\r\n    <button type=\"submit\">Add Item</button>\r\n\r\n</form>\r\n\r\n");
		for (var item : items) {
			jteOutput.writeContent("\r\n    <div>\r\n        <p>");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(item.getItemName());
			jteOutput.writeContent("</p>\r\n        <p>Price: $");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(item.getItemPrice());
			jteOutput.writeContent("</p>\r\n        <p>Quantity: ");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(item.getQuantity());
			jteOutput.writeContent("</p>\r\n        <p>Total: $");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(item.getTotal());
			jteOutput.writeContent("</p>\r\n\r\n        <form action=\"/orders/items/");
			jteOutput.setContext("form", "action");
			jteOutput.writeUserContent(item.getId());
			jteOutput.setContext("form", null);
			jteOutput.writeContent("\" method=\"post\">\r\n            <input type=\"hidden\" name=\"orderId\"");
			var __jte_html_attribute_0 = order.getId();
			if (gg.jte.runtime.TemplateUtils.isAttributeRendered(__jte_html_attribute_0)) {
				jteOutput.writeContent(" value=\"");
				jteOutput.setContext("input", "value");
				jteOutput.writeUserContent(__jte_html_attribute_0);
				jteOutput.setContext("input", null);
				jteOutput.writeContent("\"");
			}
			jteOutput.writeContent(">\r\n            <button type=\"submit\">Delete</button>\r\n        </form>\r\n    </div>\r\n");
		}
		jteOutput.writeContent("\r\n<script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js\" integrity=\"sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI\" crossorigin=\"anonymous\"></script>\r\n</body>\r\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.Order order = (edu.cwi.Order)params.get("order");
		java.util.List<edu.cwi.OrderItem> items = (java.util.List<edu.cwi.OrderItem>)params.get("items");
		render(jteOutput, jteHtmlInterceptor, order, items);
	}
}
