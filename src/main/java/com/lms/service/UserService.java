package com.lms.service;

import com.lms.entity.User;
import com.lms.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    // 登录逻辑：返回 User 对象表示成功，返回 null 表示失败
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user; // 密码正确
        }
        return null; // 用户不存在或密码错误
    }

    // 注册逻辑
    public String register(User user) {
        // 先检查用户是否存在
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return "❌ 注册失败：用户名已存在";
        }
        userMapper.save(user);
        return "✅ 注册成功";
    }
}