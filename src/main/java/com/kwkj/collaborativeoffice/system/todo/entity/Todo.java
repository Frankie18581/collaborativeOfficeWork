package com.kwkj.collaborativeoffice.system.todo.entity;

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
    private Boolean isCompleted;
    private Long userId;
}