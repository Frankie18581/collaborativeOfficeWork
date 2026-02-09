package com.kwkj.collaborativeoffice.mapper.sysmenu;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.sysmenu.SysMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysMenuMapper extends BaseDao<SysMenu> {
    //根据用户ID获取有权限的菜单
    List<SysMenu> selectListByUserId(@Param("userId") Long userId);
}
