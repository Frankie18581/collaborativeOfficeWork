package com.kwkj.collaborativeoffice.system.sysmenu.controller;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.system.sysmenu.service.SysMenuService;
import com.kwkj.collaborativeoffice.system.sysmenu.vo.SystemPermissionVo;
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
    public RespBodyObj<List<SystemPermissionVo>> getUserFullPermissions(Long userId)
    {
        Long currentUserId=(Long) SecurityContextUtils.getPrincipal();
        List<SystemPermissionVo> list=sysMenuService.getUserFullPermissions(currentUserId);
        return RespBodyObj.ok(list);
    }
}
