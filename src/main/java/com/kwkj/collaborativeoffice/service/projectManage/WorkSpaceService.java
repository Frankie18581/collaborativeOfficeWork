package com.kwkj.collaborativeoffice.service.projectManage;

import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkSpaceVo;

import java.util.List;

public interface WorkSpaceService {
    List<WorkSpaceVo> getUserWorkSpace(Long userId);
}
