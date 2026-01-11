package com.example.demo1.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * demo1
 *
 * @author PlutoCtx ctx195467@163.com
 * @version 2026/1/11 11:56
 * @since JDK17
 */

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 可以在这里添加简单的页面映射
        registry.addViewController("/").setViewName("redirect:/login");
    }
}
