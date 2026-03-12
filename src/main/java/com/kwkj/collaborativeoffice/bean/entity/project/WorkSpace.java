package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("workspace")
public class WorkSpace extends BaseBean {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("space_name")
    private String spaceName;

    @TableField("icon_color")
    private String iconColor;

    @TableField("member_count")
    private Integer memberCount;
}
