package com.kwkj.collaborativeoffice.base;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 数据访问层基类
 */
public interface BaseDao<T> extends BaseMapper<T> {
    @Select("select count(1) from ${tableName} where ${columnName} = #{code}")
    int codeExists(@Param("tableName") String tableName, @Param("columnName") String columnName, @Param("code") String code);
}