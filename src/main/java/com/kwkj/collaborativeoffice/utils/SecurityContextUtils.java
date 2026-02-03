package com.kwkj.collaborativeoffice.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * 安全上下文工具类
 * 从 Spring Security 上下文中获取当前登录用户信息
 */
public class SecurityContextUtils {
    //获取当前登录用户的Authentication对象
    public static Authentication getAuthentication()
    {
        return SecurityContextHolder.getContext().getAuthentication();
    }
    //获取当前登录用户的详细信息
    public static Object getPrincipal()
    {
        Authentication authentication=getAuthentication();
        if(authentication!=null) return authentication.getPrincipal();
        return null;
    }

    //获取用户名
    public static String getUsername()
    {
        Object principal=getPrincipal();
        if(principal instanceof UserDetails)
        {
            return ((UserDetails)principal).getUsername();
        }
        if(principal instanceof  String)
        {
            return (String) principal;
        }
        return null;
    }

    //判断用户是否已认证
    public static boolean isAuthenticated()
    {
        Authentication authentication=getAuthentication();
        return authentication!=null && authentication.isAuthenticated();
    }
}
