package com.kwkj.collaborativeoffice.system.todo.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TodoAddDto {
    @NotBlank(message="待办内容不能为空")
    @Size(max=30,message="内容长度不可超过30字符")
    private String title;

    @NotBlank(message="截止时间不能为空")
    @Future(message="截止时间必须是将来时间")
    private LocalDateTime deadline;

    private LocalDateTime reminderTime;


    @NotBlank(message="优先级不能为空")
    @Max(value = 3,message = "优先级最大为3")
    @Min(value = 1,message = "优先级最小为1")
    private Integer priority=1;
}
