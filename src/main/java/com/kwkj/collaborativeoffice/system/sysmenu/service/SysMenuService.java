package com.kwkj.collaborativeoffice.system.sysmenu.service;

import com.kwkj.collaborativeoffice.system.sysmenu.vo.SysMenuVo;
import com.kwkj.collaborativeoffice.system.sysmenu.vo.SystemPermissionVo;

import java.util.List;

public interface SysMenuService {
    List<SystemPermissionVo> getUserFullPermissions(Long userId);
}
