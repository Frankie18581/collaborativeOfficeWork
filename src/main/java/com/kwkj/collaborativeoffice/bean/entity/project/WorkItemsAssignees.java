package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("work_item_assignees")
public class WorkItemsAssignees {
    @TableField("work_item_id")
    private Long workItemId;

    @TableField("user_id")
    private Long userId;
}
