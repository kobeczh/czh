package com.example.shirodemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {

    @GetMapping("/")
    public String index() {
        return "欢迎来到Shiro Demo应用";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "请登录";
    }

    @GetMapping("/unauthorized")
    public String unauthorized() {
        return "访问被拒绝，权限不足";
    }
}
