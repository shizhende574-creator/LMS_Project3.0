package com.lms.mapper;

import com.lms.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    // 根据用户名查人（用于登录）
    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    // 注册新用户
    @Insert("INSERT INTO users(username, password, role) VALUES(#{username}, #{password}, 'USER')")
    void save(User user);
}