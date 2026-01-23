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
     * 复制对象属性
     */
    protected <S, T> T copyProperties(S source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        try {
            T target = targetClass.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            throw new RuntimeException("对象复制失败", e);
        }
    }

    /**
     * 复制对象列表
     */
    protected <S, T> List<T> copyPropertiesList(List<S> sourceList, Class<T> targetClass) {
        if (sourceList == null || sourceList.isEmpty()) {
            return new ArrayList<>();
        }
        return sourceList.stream()
                .map(source -> copyProperties(source, targetClass))
                .collect(Collectors.toList());
    }
}