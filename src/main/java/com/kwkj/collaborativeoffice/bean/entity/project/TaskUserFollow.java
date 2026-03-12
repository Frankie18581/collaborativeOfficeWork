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
@TableName("task_user_follow")
public class TaskUserFollow extends BaseBean {
    // 主键ID
    @TableId(type = IdType.AUTO)
    private Long id;

    // 用户ID
    @TableField("user_id")
    private Long userId;

    // 被关注对象的ID
    @TableField("target_id")
    private Long targetId;

    // 被关注对象的类型
    @TableField("target_type")
    private String targetType;
}
