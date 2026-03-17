package com.kwkj.collaborativeoffice.controller.projectManage;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.vo.projectManage.WorkSpaceVo;
import com.kwkj.collaborativeoffice.service.projectManage.WorkSpaceService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/project")
public class WorkSpaceController extends BaseController {
    @Resource
    WorkSpaceService workSpaceService;

    /**
     * 获取用户所有工作空间
     * GET /project/getWorkspace
     */
    @GetMapping("/getWorkspace")
    public RespBodyObj<List<WorkSpaceVo>> getUserWorkSpace(){
        List<WorkSpaceVo> result=workSpaceService.getUserWorkSpace(getUserId());
        return RespBodyObj.ok(result);
    }
}
