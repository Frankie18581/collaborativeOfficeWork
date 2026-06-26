package com.kwkj.collaborativeoffice.service.projectManage;

import com.kwkj.collaborativeoffice.bean.dto.projectManage.WorkItemsQueryDto;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkItemsVo;

import java.util.List;

public interface WorkItemsService {
    List<WorkItemsVo> getWorkItems(WorkItemsQueryDto queryDto,Long userId);
}
