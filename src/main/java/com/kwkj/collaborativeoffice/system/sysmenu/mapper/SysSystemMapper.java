package com.kwkj.collaborativeoffice.system.sysmenu.mapper;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.system.sysmenu.entity.SysSystem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysSystemMapper extends BaseDao<SysSystem> {
    //根据用户id获取有权限的系统
    List<SysSystem> selectListByUserId(@Param("userId") Long userId);
}
