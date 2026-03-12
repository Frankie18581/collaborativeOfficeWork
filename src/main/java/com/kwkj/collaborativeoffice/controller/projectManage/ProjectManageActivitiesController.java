package com.kwkj.collaborativeoffice.controller.projectManage;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageActivitiesVo;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageActivitiesService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectManageActivitiesController extends BaseController {
    @Resource
    private ProjectManageActivitiesService activitiesService;

    /**
     * 获取用户最近一个月的动态
     */
    @GetMapping("/activities")
    public RespBodyObj<List<ProjectManageActivitiesVo>> getMyActivities(){
        List<ProjectManageActivitiesVo> result=activitiesService.getMyActivities(getUserId());
        return RespBodyObj.ok(result);
    }
}
