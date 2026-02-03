package com.kwkj.collaborativeoffice.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.kwkj.collaborativeoffice.utils.SecurityContextUtils;
import org.apache.ibatis.javassist.tools.reflect.Metaobject;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class MyMetaObjectHandle implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject)
    {
        //获取当前时间
        Date now=new Date();
        //获取当前登录用户ID
        Authentication auth = SecurityContextUtils.getAuthentication();
        Long currentUserId = (Long) auth.getPrincipal();

        this.strictInsertFill(metaObject,"createTime",Date.class,now);
        this.strictInsertFill(metaObject,"updateTime",Date.class,now);

        if(currentUserId!=null)
        {
            this.strictInsertFill(metaObject,"createBy",Long.class,currentUserId);
            this.strictInsertFill(metaObject,"updateBy",Long.class,currentUserId);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject)
    {
        //只处理updateTime和updateBy
        this.strictUpdateFill(metaObject,"updateTime",Date.class,new Date());
        Authentication auth = SecurityContextUtils.getAuthentication();
        Long currentUserId = (Long) auth.getPrincipal();
        if(currentUserId!=null) this.strictUpdateFill(metaObject,"updateBy",Long.class,currentUserId);

    }
}
