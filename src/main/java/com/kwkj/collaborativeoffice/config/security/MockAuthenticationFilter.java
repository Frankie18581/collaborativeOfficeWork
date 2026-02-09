package com.kwkj.collaborativeoffice.config.security;


import com.kwkj.collaborativeoffice.utils.SecurityContextUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * 开发环境下的模拟认证过滤器
 */
@Component
@Qualifier("customAuthenticationFilter")
@Profile("dev")  //只在dev环境下生效
public class MockAuthenticationFilter extends OncePerRequestFilter {
    private  static  final Long MOCK_USER_ID=123L;
    @Override
    protected  void doFilterInternal(HttpServletRequest request,
                                     HttpServletResponse response,
                                     FilterChain filterChain) throws ServletException, IOException{
        System.out.println("--- [DEV MODE] MockAuthenticationFilter is running! ---"); //删
        //创建一个假的Authentication object
        UsernamePasswordAuthenticationToken authentication=
                new UsernamePasswordAuthenticationToken(
                        MOCK_USER_ID,
                        null,
                        Collections.emptyList()
                );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request,response);
    }
}
