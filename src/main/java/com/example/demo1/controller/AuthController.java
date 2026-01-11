package com.example.demo1.controller;

import com.example.demo1.entity.User;
import com.example.demo1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * demo1
 * 控制器
 *
 * @author PlutoCtx ctx195467@163.com
 * @version 2026/1/11 11:16
 * @since JDK17
 */

//@RestController
@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // 返回注册页面
    @GetMapping("/register")
    public String showRegisterPage() {
        return "auth/register";
    }

    // 返回登录页面
    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    // 返回欢迎页面
    @GetMapping("/welcome")
    public String showWelcomePage() {
        return "auth/welcome";
    }

    // 处理注册请求
    @PostMapping("/api/register")
    @ResponseBody
    public ResponseEntity<Map<String, String>> register(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();
        String result = userService.registerUser(user);

        if ("注册成功".equals(result)) {
            response.put("status", "success");
            response.put("message", "注册成功，请登录");
        } else {
            response.put("status", "error");
            response.put("message", result);
        }

        return ResponseEntity.ok(response);
    }

    // 处理登录请求
    @PostMapping("/api/login")
    @ResponseBody
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        Map<String, String> response = new HashMap<>();

        String result = userService.loginUser(username, password);

        if ("登录成功".equals(result)) {
            response.put("status", "success");
            response.put("message", "登录成功");
        } else {
            response.put("status", "error");
            response.put("message", result);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public String showIndexPage() {
        return "redirect:/login";
    }
}
