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
@TableName("project_manage_activity_log")
public class ProjectManageActivityLog extends BaseBean {
    // 主键 ID
    @TableId(type = IdType.AUTO)
    private Long id;

    // 用户 ID
    @TableField("user_id")
    private Long userId;

    // 工作空间 ID
    @TableField("workspace_id")
    private Long workspaceId;

    // 动作类型
    @TableField("action_type")
    private String actionType;

    // 操作对象 ID
    @TableField("target_id")
    private Long targetId;

    // 操作对象类型
    @TableField("target_type")
    private String targetType;

    // 内容快照
    @TableField("content_snapshot")
    private String content_snapshot;
}
