package com.kwkj.collaborativeoffice.system.sysmenu.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu")
public class SysMenu extends BaseBean{
    @TableField("system_id")
    private Long systemId;

    //父菜单ID (0代表根节点)
    @TableField("parent_id")
    private Long parentId;

    private String title;

    //0=目录, 1=菜单
    private Integer type;
    @TableField("route_path")
    private String routePath;

    @TableField("icon_key")
    private String iconKey;

    private Long sort;

    @TableField("is_hidden")
    private Boolean isHidden;
}
