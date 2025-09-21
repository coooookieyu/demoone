package com.example.demoone.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LoginController {
    @PostMapping("/register")
    public String register(String u, String p) {
        return "注册成功 u=" + u + " p=" + p;
    }

    @PostMapping("/login")
    public String login(String u, String p) {
        return "登录成功 u=" + u + " p=" + p;
    }

    @GetMapping("/user")
    public String user() {
        return "用户信息 demo/123456";
    }

    @PostMapping("/logout")
    public String logout() {
        return "退出成功";
    }
}
