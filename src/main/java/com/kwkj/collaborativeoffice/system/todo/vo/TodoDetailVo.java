package com.kwkj.collaborativeoffice.system.todo.vo;

import lombok.Data;

@Data
public class TodoDetailVo {
    private Long id; //待办ID
    private String title;

    private Boolean isCompleted;
    private Integer priority; //优先级数字
    //展示字段
    private String deadline; //格式化后字符串
    private String reminderTime;
    private String priorityLabel; //高中低
    private String priorityTagType; //success waring等前端样式

}
