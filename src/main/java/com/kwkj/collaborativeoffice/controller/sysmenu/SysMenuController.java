package com.kwkj.collaborativeoffice.controller.sysmenu;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.service.sysmenu.SysMenuService;
import com.kwkj.collaborativeoffice.bean.vo.sysmenu.SystemPermissionVo;
import com.kwkj.collaborativeoffice.utils.SecurityContextUtils;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/system/menu")
@Valid
public class SysMenuController extends BaseController {
    @Resource
    private SysMenuService sysMenuService;
    /**
     * GET /api/system/menu/user-permissions
     */
    @GetMapping("/user-permissions")
    public RespBodyObj<List<SystemPermissionVo>> getUserFullPermissions() {
        List<SystemPermissionVo> list=sysMenuService.getUserFullPermissions(getUserId());
        return RespBodyObj.ok(list);
    }
}
