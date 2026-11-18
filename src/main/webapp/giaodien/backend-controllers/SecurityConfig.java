package com.tartsaigon.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Sử dụng BCrypt để mã hóa mật khẩu khi lưu vào DB (Khuyến nghị bảo mật)
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Tắt CSRF để dễ dàng kết nối REST API từ Frontend (trong môi trường phát triển)
            .csrf(csrf -> csrf.disable())
            
            // Cấu hình phân quyền API
            .authorizeHttpRequests(auth -> auth
                // Cho phép tất cả mọi người truy cập API Đăng nhập/Đăng xuất
                .requestMatchers("/api/auth/**").permitAll()
                
                // Cho phép truy cập công khai trang khách hàng và menu
                .requestMatchers("/giaodien/customer.html", "/giaodien/css/**", "/giaodien/js/**", "/giaodien/img/**", "/giaodien/vd/**").permitAll()
                
                // Tất cả các request khác (đặc biệt là các API quản trị) cần được xác thực trong dự án thực tế
                .anyRequest().permitAll() // Đặt permitAll ở đây để nhóm dễ chạy thử nghiệm offline trước
            )
            
            // Cấu hình form login (nếu nhóm sử dụng form mặc định của Spring Security)
            .formLogin(form -> form
                .loginPage("/giaodien/login.html") // Link trang đăng nhập tự thiết kế
                .loginProcessingUrl("/api/auth/spring-login")
                .defaultSuccessUrl("/giaodien/index.html", true)
                .permitAll()
            )
            
            .logout(logout -> logout
                .logoutUrl("/api/auth/spring-logout")
                .logoutSuccessUrl("/giaodien/login.html")
                .permitAll()
            );

        return http.build();
    }
}
