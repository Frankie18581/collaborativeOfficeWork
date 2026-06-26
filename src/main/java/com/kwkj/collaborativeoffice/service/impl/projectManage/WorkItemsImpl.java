package com.kwkj.collaborativeoffice.service.impl.projectManage;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.projectManage.WorkItemsQueryDto;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkItems;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkItemsVo;
import com.kwkj.collaborativeoffice.mapper.projectManage.WorkItemsMapper;
import com.kwkj.collaborativeoffice.service.projectManage.WorkItemsService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkItemsImpl extends BaseService<WorkItemsMapper,WorkItems> implements WorkItemsService {
    @Resource
    WorkItemsMapper workItemsMapper;
    @Override
    public List<WorkItemsVo> getWorkItems(WorkItemsQueryDto queryDto,Long userId){
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        LambdaQueryWrapper<WorkItems> wrapper = new LambdaQueryWrapper<>();
        // todo:需要筛选 处理人id==userId 吗 ?
        if(queryDto.getWorkSpaceId() != null){
            wrapper.eq(WorkItems::getWorkspaceId,queryDto.getWorkSpaceId());
        }
        if(queryDto.getCompleteStatus()!=null){
            wrapper.eq(WorkItems::getCompleteStatus,queryDto.getCompleteStatus());
        }
        if(queryDto.getCreateStatus()!=null){
            wrapper.eq(WorkItems::getCreateStatus,queryDto.getCreateStatus());
        }
        wrapper.orderByDesc(WorkItems::getCreateTime);
        List<WorkItems> entities = this.list(wrapper);
        return toTargetList(WorkItemsVo.class,entities);
    }
}
