package com.kwkj.collaborativeoffice.mapper.projectManage;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkItems;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkItemsAssignees;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WorkItemAssigneeMapper extends BaseDao<WorkItemsAssignees> {
}
