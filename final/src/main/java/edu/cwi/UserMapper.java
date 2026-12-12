package edu.cwi;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
//Adds new user to DB
    @Insert("""
        INSERT INTO users (username, password, email, first_name, last_name, role)
        VALUES (#{username}, #{password}, #{email}, #{firstName}, #{lastName}, #{role})
        """)
        
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
// I didn't need to alias, but I did it just to be safe
    @Select("""
        SELECT
            user_id AS id,
            username,
            password,
            email,
            first_name AS firstName,
            last_name AS lastName,
            role
        FROM users
        WHERE username = #{username}
        """)
    User getByUsername(String username);

    @Select("""
        SELECT
            user_id AS id,
            username,
            password,
            email,
            first_name AS firstName,
            last_name AS lastName,
            role
        FROM users
        WHERE user_id = #{id}
        """)
    User getById(int id);
}