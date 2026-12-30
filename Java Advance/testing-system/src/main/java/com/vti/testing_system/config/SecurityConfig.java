package com.vti.testing_system.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private AuthEntryPoint authEntryPoint;

    @Autowired
    private AuthAccessDeniedHandler authAccessDeniedHandler;

    @Bean
    public PasswordEncoder passwordEncoder() {// phương thức max hóa password
        return new BCryptPasswordEncoder();
    }

    @Bean// hỗ trợ check thông tin đăng nhập
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http.csrf(csrf ->csrf.disable())
//                .httpBasic(Customizer.withDefaults())// dùng basic authen
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(author -> author// phân quyền
                        .requestMatchers("/api/v1/auth/login", "/api/v1/auth/register", "/api/v1/auth/forgot-password"
                        , "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()// các api nay ko cần đăng nhập
                        .requestMatchers(HttpMethod.POST, "/api/v1/accounts").hasAnyAuthority("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/accounts").hasAnyAuthority("ADMIN")
//                        .requestMatchers(HttpMethod.DELETE, "/api/v1/accounts").hasAuthority("ADMIN")// 3api này chỉ có account role ADMIN mới call dc
                        .anyRequest().authenticated()// các api còn lại chi cần có tài khoản là call dc
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(authEntryPoint)//loi xac thuc 401
                        .accessDeniedHandler(authAccessDeniedHandler)// loi phan quyen 403
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

}
