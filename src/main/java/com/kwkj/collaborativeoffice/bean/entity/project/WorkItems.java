package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("work_items")
public class WorkItems extends BaseBean {
    @TableId(type = IdType.AUTO)
    private Long id;

    //完成状态：0代办，1已办
    @TableField("complete_status")
    private Integer completeStatus;

    // 创建状态：0草稿，1已创建
    @TableField("create_status")
    private Integer createStatus;

    @TableField("workspace_id")
    private Long workspaceId;

    private String title;

    // 流程状态：0规划中，1实现中，2已拒绝
    @TableField("flow_status")
    private Integer flowStatus;

    // 优先级：0High,1Middle,2Low,3NiceToHave
    private Integer priority;

    @TableField("estimated_end_date")
    private LocalDate estimatedEndDate;

    // 业务类型：0需求，1缺陷，2任务，3看板卡片
    @TableField("business_type")
    private Integer businessType;

    @TableField("parent_id")
    private Long parentId;

    private String content;

    @TableField(exist = false)
    private List<Long> assigneeUserId;
}
