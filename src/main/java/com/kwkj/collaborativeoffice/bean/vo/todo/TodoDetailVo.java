package com.kwkj.collaborativeoffice.bean.vo.todo;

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
    private String priorityTagType; //success warning等前端样式

}
