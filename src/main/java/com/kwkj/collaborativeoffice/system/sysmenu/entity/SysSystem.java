package com.kwkj.collaborativeoffice.system.sysmenu.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_system")
public class SysSystem extends BaseBean {
    private String name;
    private String code;
    private Long sort;
}
