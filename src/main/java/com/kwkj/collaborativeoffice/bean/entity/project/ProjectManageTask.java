package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("project_manage_task")
public class ProjectManageTask extends BaseBean {
    // 主键 ID
    @TableId(type = IdType.AUTO)
    private Long id;

    // 代办任务标题
    private String title;

    // 工作空间 ID
    @TableField("workspace_id")
    private Long workspaceId;

    // 代办任务类型
    // 0-需求，1-缺陷，2-任务，3-看板卡片
    private Integer type;

    // 状态
    // 0-代办 1-进行中 2-已完成
    @TableField("complete_status")
    private Integer completeStatus;

    // 优先级：0-低，1-中，2-高
    private Integer priority;

    // 当前处理人 ID
    @TableField("assignee_id")
    private Long assigneeId;

    // 截止日期
    @TableField("due_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private LocalDateTime dueDate;
}
