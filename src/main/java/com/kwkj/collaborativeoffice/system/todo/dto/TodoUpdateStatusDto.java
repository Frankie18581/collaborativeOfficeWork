package com.kwkj.collaborativeoffice.system.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TodoUpdateStatusDto {
    @NotNull(message = "完成状态不能为空")
    private Boolean isCompleted;
}
