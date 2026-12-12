package edu.cwi;

import io.javalin.Javalin;
import io.javalin.http.UnauthorizedResponse;
import io.javalin.rendering.template.JavalinJte;
import io.javalin.http.staticfiles.Location;
import java.util.List;
import static io.javalin.apibuilder.ApiBuilder.*;

public class App {

    public static void main(String[] args) { // Very similar to previous project

        var app = Javalin.create(config -> {

            config.staticFiles.add("/public", Location.CLASSPATH);
            config.fileRenderer(new JavalinJte());

            config.routes.apiBuilder(() -> {

                path("/register", () -> {
                    get(ctx -> ctx.result("/register.html"));
                    post(UsersController::create);
                });

                path("/login", () -> {
                    get(ctx -> ctx.result("/login.html"));
                    post(UsersController::authenticateUser);
                });

                path("/logout", () -> {
                    get(UsersController::logout);
                });

                path("/orders", List.of(AppRole.CUSTOMER, AppRole.ADMIN), () -> {
                    get(OrdersController::getOrders);
                    post(OrdersController::createOrder);

                    path("/{id}", () -> {
                        get(OrdersController::getOrder);
                        post(OrdersController::createOrderItem);
                    });
                });

                path("/orders/items/{id}", List.of(AppRole.CUSTOMER, AppRole.ADMIN), () -> {
                    // delete(OrdersController::deleteOrderItem); Struggled to get delete to work- so this part is unfinished
                });
            });

            config.routes.beforeMatched(ctx -> {

                if (ctx.routeRoles().isEmpty()) {
                    return;
                }

                String role = ctx.cookieStore().get("user-role");

                if (role == null) {
                    throw new UnauthorizedResponse();
                }

                AppRole appRole = AppRole.valueOf(role);

                if (!ctx.routeRoles().contains(appRole)) {
                    throw new UnauthorizedResponse();
                }
            });

            config.routes.get("/", ctx -> ctx.redirect("/login.html"));
        }).start(7070);
    }
}