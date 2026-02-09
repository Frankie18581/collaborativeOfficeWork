package com.kwkj.collaborativeoffice.system.sysmenu.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SysMenuVo {
    private Long id;
    private Long parentId;
    private String title;
    private Integer type; //0=目录，1=菜单
    private String routePath;
    private String iconKey;
    private Integer sort;
    private Boolean isHidden;
    //子菜单列表
    private List<SysMenuVo> children=new ArrayList<>();
}
