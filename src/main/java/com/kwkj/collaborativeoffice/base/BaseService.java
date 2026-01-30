package com.kwkj.collaborativeoffice.base;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.enums.HttpCode;
import com.kwkj.collaborativeoffice.exception.GlobalException;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;


import java.lang.reflect.Constructor;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 服务基类
 */
public class BaseService<M extends BaseDao<T>, T> extends ServiceImpl<M, T> {
    protected ObjectMapper objectMapper = new ObjectMapper();
    @Resource
    protected HttpServletRequest request;

    protected void hasCurrentUser(Integer userId){
        if (userId == null) {
            throw new GlobalException(HttpCode.FORBIDDEN, "当前用户不存在");
        }
    }

    protected List<String> filterStringList(List<String> list){
        if (list == null) {
            return new ArrayList<>();
        }
        if (ObjectUtils.isEmpty(list)) {
            return list;
        }
        return list.stream().filter(StringUtils::hasText).distinct().collect(Collectors.toList());
    }

    /**
     * 安全判断Integer类型字段是否有效
     */
    protected boolean isIntegerValid(Integer value) {
        return value != null && value > 0;
    }

    /**
     * 安全判断Long类型字段是否有效
     */
    protected boolean isLongValid(Long value) {
        return value != null && value > 0;
    }

    /**
     * 构建分页查询条件
     */
    protected <E> Page<E> buildPage(Integer current, Integer size) {
        if (current == null || current <= 0) {
            current = 1;
        }
        if (size == null || size <= 0) {
            size = 10;
        }
        return new Page<>(current, size);
    }

    /**
     * 将可变对象数组转换成对象List
     *
     * @param sourceObject 可变对象数组
     * @return 对象List
     */
    protected <V> List<V> objectsToList(V... sourceObject)  {
        List<V> list = new ArrayList<>();
        if (sourceObject == null) {
            return list;
        }
        list.addAll(Arrays.asList(sourceObject));
        return list;
    }

    /**
     * 源Page转换为目标对象Page
     *
     * @param targetClass 目标对象类
     * @param sourcePage 源Page
     * @return 目标Page
     */
    public <V> Page<V> toTargetPage(Class<V> targetClass, Page<?> sourcePage) {
        if (sourcePage == null) {
            return new Page<>();
        }
        Page<V> targetPage = new Page<>();
        BeanUtils.copyProperties(sourcePage, targetPage);
        targetPage.setRecords(toTargetList(targetClass, sourcePage.getRecords()));
        return targetPage;
    }
    /**
     * 源List转换为目标List
     *
     * @param targetClass 目标对象类
     * @param sourceObjectList 源List
     * @return 目标List
     */
    protected <V> List<V> toTargetList(Class<V> targetClass, List<?> sourceObjectList)  {
        if (ObjectUtils.isEmpty(sourceObjectList) || targetClass == null) {
            return new ArrayList<>();
        }
        try {
            Constructor<V> constructor = targetClass.getConstructor();
            return sourceObjectList.stream().map(item -> toTargetObject(constructor, item)).collect(Collectors.toList());
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }

    }
    /**
     * 源对象转换为目标对象
     *
     * @param targetClass 目标对象类
     * @param sourceObject 源对象
     * @return 目标List
     */
    protected <V> V toTargetObject(Class<V> targetClass, Object sourceObject)  {
        if (targetClass == null) {
            return null;
        }
        try {
            return toTargetObject(targetClass.getConstructor(), sourceObject);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    protected <V> V toTargetObject(Constructor<V> constructor, Object sourceObject)  {
        if (constructor == null || sourceObject == null) {
            return null;
        }
        try {
            V targetObject = constructor.newInstance();
            BeanUtils.copyProperties(sourceObject, targetObject);
            return targetObject;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}