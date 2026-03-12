package com.kwkj.collaborativeoffice.controller.projectManage;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.projectManage.ProjectManageTaskDto;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskVo;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectManageTaskController extends BaseController {
    @Resource
    private ProjectManageTaskService projectTaskService;

    /**
     * 根据条件筛选代办任务
     * get /project/task
     */
    @GetMapping("/task")
    public RespBodyObj<List<ProjectManageTaskVo>> getProjectManageTaskBySearch(ProjectManageTaskDto queryDto){
        List<ProjectManageTaskVo> result=projectTaskService.getProjectManageTaskBySearch(queryDto,getUserId());
        return RespBodyObj.ok(result);
    }
}
