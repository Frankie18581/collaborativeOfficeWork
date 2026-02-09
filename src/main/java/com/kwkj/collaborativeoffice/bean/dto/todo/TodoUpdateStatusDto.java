package com.kwkj.collaborativeoffice.bean.dto.todo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TodoUpdateStatusDto {
    @NotNull(message = "完成状态不能为空")
    private Boolean isCompleted;
}
