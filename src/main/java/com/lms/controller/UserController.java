package com.lms.controller;

import com.lms.entity.User;
import com.lms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    // 登录接口：POST /login
    @PostMapping("/login")
    public String login(@RequestBody User loginUser) {
        User user = userService.login(loginUser.getUsername(), loginUser.getPassword());
        if (user != null) {
            // 这里简单返回带ID的成功信息，实际开发会发 Token
            return "✅ 登录成功！欢迎你，" + user.getUsername() + " (ID:" + user.getId() + ")";
        }
        return "❌ 登录失败：用户名或密码错误";
    }

    // 注册接口：POST /register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }
}