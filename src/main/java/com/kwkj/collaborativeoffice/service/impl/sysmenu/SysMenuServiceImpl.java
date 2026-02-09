package com.kwkj.collaborativeoffice.service.impl.sysmenu;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.sysmenu.SysMenu;
import com.kwkj.collaborativeoffice.bean.entity.sysmenu.SysSystem;
import com.kwkj.collaborativeoffice.mapper.sysmenu.SysMenuMapper;
import com.kwkj.collaborativeoffice.mapper.sysmenu.SysSystemMapper;
import com.kwkj.collaborativeoffice.service.sysmenu.SysMenuService;
import com.kwkj.collaborativeoffice.bean.vo.sysmenu.SysMenuVo;
import com.kwkj.collaborativeoffice.bean.vo.sysmenu.SystemPermissionVo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysMenuServiceImpl extends BaseService<SysMenuMapper, SysMenu> implements SysMenuService {

    @Resource
    private SysMenuMapper sysMenuMapper;
    @Resource
    private SysSystemMapper sysSystemMapper;

    @Override
    public List<SystemPermissionVo> getUserFullPermissions(Long userId)
    {
        //todo:应按照userId的权限查询，这里先查询所有
        List<SysSystem> systems= sysSystemMapper.selectList(new LambdaQueryWrapper<SysSystem>().orderByAsc(SysSystem::getSort));
        List<SysMenu> allMenus=sysMenuMapper.selectList(new LambdaQueryWrapper<SysMenu>().orderByAsc(SysMenu::getSort));

        //组装数据
        return systems.stream().map(system->{
            SystemPermissionVo vo=new SystemPermissionVo();
            BeanUtils.copyProperties(system,vo);

            //过滤属于当前系统的子菜单，并转vo
            List<SysMenuVo> systemMenus=allMenus.stream()
                    .filter(m->m.getSystemId().equals(system.getId()))
                    .map(m->toTargetObject(SysMenuVo.class,m)).collect(Collectors.toList());

            //构建该系统下的菜单树
            vo.setMenuTree(buildTree(systemMenus,0L));
            return vo;
        }).collect(Collectors.toList());
    }

    //递归构建菜单树
    private List<SysMenuVo> buildTree(List<SysMenuVo> allNodes,Long parentId)
    {
        return allNodes.stream().filter(node->node.getParentId().equals(parentId))
                .map(node->{
                    node.setChildren(buildTree(allNodes,node.getId()));
                    return node;
                }).collect(Collectors.toList());
    }
}
