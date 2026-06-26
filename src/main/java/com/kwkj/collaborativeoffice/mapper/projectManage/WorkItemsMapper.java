package com.kwkj.collaborativeoffice.mapper.projectManage;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.dto.projectManage.WorkItemsQueryDto;
import com.kwkj.collaborativeoffice.bean.entity.project.WorkItems;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkItemsVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface WorkItemsMapper extends BaseDao<WorkItems> {
    Page<WorkItemsVo> selectWorkItemsPage(Page<?> page, @Param("query") WorkItemsQueryDto query, @Param("userId") Long userId);
}
