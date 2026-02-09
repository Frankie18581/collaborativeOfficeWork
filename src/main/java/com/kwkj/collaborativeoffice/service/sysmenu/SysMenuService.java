package com.kwkj.collaborativeoffice.service.sysmenu;

import com.kwkj.collaborativeoffice.bean.vo.sysmenu.SystemPermissionVo;

import java.util.List;

public interface SysMenuService {
    List<SystemPermissionVo> getUserFullPermissions(Long userId);
}
