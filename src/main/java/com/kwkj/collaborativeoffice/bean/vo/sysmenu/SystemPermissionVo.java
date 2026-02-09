package com.kwkj.collaborativeoffice.bean.vo.sysmenu;

import lombok.Data;

import java.util.List;

@Data
public class SystemPermissionVo {
    //一个系统列表，每个系统带自己的菜单树
    private Long id;
    private String name;
    private String code;
    private Long sort;

    private List<SysMenuVo> menuTree;
}
