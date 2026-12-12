package edu.cwi;

import io.javalin.http.Context;
import io.javalin.http.UnauthorizedResponse;
import org.apache.ibatis.session.SqlSession;
import org.mindrot.jbcrypt.BCrypt;

public class UsersController {

    public static void create(Context ctx) {

        User user = ctx.bodyAsClass(User.class);
        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

        user.setPassword(hashedPassword);

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper userMapper = session.getMapper(UserMapper.class);

            userMapper.insert(user);
            session.commit();
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());
            ctx.redirect("/orders");
        }
    }

        public static void authenticateUser(Context ctx) { // Very similar to what I did before

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);
            User user = userMapper.getByUsername(username);

            if (user == null) {
                ctx.cookieStore().clear();
                throw new UnauthorizedResponse();
            }

            if (!BCrypt.checkpw(password, user.getPassword())) {
                ctx.cookieStore().clear();
                throw new UnauthorizedResponse();
            }
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());
            ctx.redirect("/orders");
        }
    }

    public static void logout(Context ctx) { // Logout redirects to the login page
        ctx.cookieStore().clear();
        ctx.redirect("/login.html");
    }
}