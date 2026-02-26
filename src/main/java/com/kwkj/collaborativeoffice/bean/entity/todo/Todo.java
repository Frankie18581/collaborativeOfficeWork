package com.kwkj.collaborativeoffice.bean.entity.todo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_todo") 
public class Todo extends BaseBean {

    private String title;
    private LocalDateTime deadline;
    private LocalDateTime reminderTime;
    private Integer priority;
    @TableField("is_completed")
    private Boolean isCompleted;
    private Long userId;
}