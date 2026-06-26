package com.kwkj.collaborativeoffice.bean.dto.projectManage;

import com.kwkj.collaborativeoffice.base.BasePageDto;
import lombok.Data;

@Data
public class WorkItemsQueryDto extends BasePageDto {
    private Long workSpaceId;
    private Integer completeStatus; // 代办/已办
    private Integer createStatus; // 已创建/草稿
    private Boolean isFollowed; // 是否已关注
}
