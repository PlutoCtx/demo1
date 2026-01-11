package com.example.demo1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

/**
 * demo1
 * 安全配置
 *
 * @author PlutoCtx ctx195467@163.com
 * @version 2026/1/11 11:19
 * @since JDK17
 */

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  // 禁用CSRF保护
                .authorizeHttpRequests(auth -> auth  // 注意：这里是 authorizeHttpRequests，不是 authorizeRequests
                        // 使用 requestMatchers 替代已移除的 antMatchers
                        .requestMatchers("/", "/register", "/login", "/welcome", "/css/**", "/js/**", "/api/**").permitAll() // 允许所有用户访问
                        .anyRequest().authenticated() // 所有其他请求都需要认证
                )
                // 使用 Lambda DSL 配置表单登录，以正确设置 loginPage
                .formLogin(form -> form
                        .loginPage("/login") // 指定自定义登录页路径
                        .defaultSuccessUrl("/welcome", true) // 登录成功后的跳转页面
                        .permitAll() // 允许所有用户访问登录页面
                );

        return http.build();


        //http
        //        .csrf().disable()  // 禁用CSRF保护以便测试
        //        .authorizeHttpRequests(authorize -> authorize
        //                .antMatchers("/", "/register", "/login", "/welcome",
        //                        "/css/**", "/js/**", "/api/**").permitAll()
        //                .anyRequest().authenticated()
        //        )
        //        .formLogin(formLogin -> formLogin
        //                .loginPage("/login")
        //                .defaultSuccessUrl("/welcome", true)
        //                .permitAll()
        //        );
        //
        //return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
//@Configuration
//public class SecurityConfig extends WebSecurityConfigurerAdapter {
//
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http
//                .csrf().disable()  // 禁用CSRF保护以便测试
//                .authorizeRequests()
//                .antMatchers("/", "/register", "/login", "/welcome", "/css/**", "/js/**").permitAll()
//                .anyRequest().authenticated()
//                .and()
//                .formLogin()
//                .loginPage("/login")
//                .defaultSuccessUrl("/welcome", true)
//                .permitAll();
//    }
//}
