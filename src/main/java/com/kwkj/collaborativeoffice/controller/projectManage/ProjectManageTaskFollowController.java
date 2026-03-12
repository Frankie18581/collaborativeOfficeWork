package com.kwkj.collaborativeoffice.controller.projectManage;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.ProjectManageTaskFollowVo;
import com.kwkj.collaborativeoffice.service.projectManage.ProjectManageTaskFollowService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectManageTaskFollowController extends BaseController {
    @Resource
    private ProjectManageTaskFollowService followService;

    /**
     * 获取用户的所有关注任务
     * get /project/followTask
     */
    @GetMapping("/followTask")
    public RespBodyObj<List<ProjectManageTaskFollowVo>> getUserTaskFollow(){
        List<ProjectManageTaskFollowVo> result=followService.getUserTaskFollow(getUserId());
        return RespBodyObj.ok(result);
    }
}
