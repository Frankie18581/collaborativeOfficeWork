package com.kwkj.collaborativeoffice.config;

import com.kwkj.collaborativeoffice.config.security.JwtAuthenticationTokenFilter;
import jakarta.servlet.Filter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    //private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;  修改
    @Qualifier("customAuthenticationFilter") //修改，最后删掉
    private Filter authenticationFilter; // 修改 最后删掉

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws  Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/sys/login","/sys/register").permitAll()
                        .requestMatchers("/doc.html","/webjars/**","/swagger-resources/**","/v3/api-docs/**").permitAll()
                        .anyRequest().authenticated())
                //.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);
                .addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    // 暴露 AuthenticationManager Bean，如果在登录接口需要用到 Spring Security 的认证功能
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration
                                                       authenticationConfiguration) throws  Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}
