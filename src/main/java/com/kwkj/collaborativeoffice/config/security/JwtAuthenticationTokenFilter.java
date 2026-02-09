package com.kwkj.collaborativeoffice.config.security;

import com.auth0.jwt.interfaces.Claim;
import com.kwkj.collaborativeoffice.utils.JwtTokenUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/**
 * JWT认证过滤器
 */
@Component
@Qualifier("customAuthenticationFilter")
@Profile("!dev") //非dev环境下生效
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        //获取Token
        String bearerToken=request.getHeader("Authorization");
        String token=jwtTokenUtil.extractTokenFromHeader(bearerToken);
        //验证Token是否有效，且当前上下文是否为空
        if(StringUtils.hasText(token)&& SecurityContextHolder.getContext().getAuthentication()==null) {
            if(jwtTokenUtil.validateToken(token)) {
                Map<String, Claim> claims=jwtTokenUtil.getClaimsFromToken(token);
                if(claims!=null) {
                    //userId和username 和没写的UserDetailsService
                    Long userId=claims.get("userId").asLong();
                    String username=claims.get("username").asString();

                    //构建Authentication对象
                    UsernamePasswordAuthenticationToken authentication=
                            new UsernamePasswordAuthenticationToken(userId,null, Collections.emptyList());

                    //设置到上下文
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }
        //放行
        chain.doFilter(request,response);
    }
}
