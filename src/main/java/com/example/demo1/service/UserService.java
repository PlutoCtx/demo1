package com.example.demo1.service;

import com.example.demo1.entity.User;
import com.example.demo1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * demo1
 * 服务层
 *
 * @author PlutoCtx ctx195467@163.com
 * @version 2026/1/11 11:18
 * @since JDK17
 */

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // 注入PasswordEncoder Bean

    // 用户注册
    public String registerUser(User user) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(user.getUsername())) {
            return "用户名已存在";
        }

        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(user.getEmail())) {
            return "邮箱已被注册";
        }

        // 加密密码并保存用户
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "注册成功";
    }

    // 用户登录验证
    public String loginUser(String username, String password) {
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return "登录成功";
            } else {
                return "密码错误";
            }
        } else {
            return "用户不存在";
        }
    }

    // 根据用户名获取用户
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}

//@Service
//public class UserService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//
//    // 用户注册
//    public String registerUser(User user) {
//        // 检查用户名是否已存在
//        if (userRepository.existsByUsername(user.getUsername())) {
//            return "用户名已存在";
//        }
//
//        // 检查邮箱是否已存在
//        if (userRepository.existsByEmail(user.getEmail())) {
//            return "邮箱已被注册";
//        }
//
//        // 加密密码并保存用户
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        userRepository.save(user);
//        return "注册成功";
//    }
//
//    // 用户登录验证
//    public String loginUser(String username, String password) {
//        Optional<User> userOptional = userRepository.findByUsername(username);
//
//        if (userOptional.isPresent()) {
//            User user = userOptional.get();
//            if (passwordEncoder.matches(password, user.getPassword())) {
//                return "登录成功";
//            } else {
//                return "密码错误";
//            }
//        } else {
//            return "用户不存在";
//        }
//    }
//
//    // 根据用户名获取用户
//    public Optional<User> getUserByUsername(String username) {
//        return userRepository.findByUsername(username);
//    }
//}
//
