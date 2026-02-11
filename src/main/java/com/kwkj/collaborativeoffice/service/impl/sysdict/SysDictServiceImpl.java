package com.kwkj.collaborativeoffice.service.impl.sysdict;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;
import com.kwkj.collaborativeoffice.mapper.sysdict.SysDictMapper;
import com.kwkj.collaborativeoffice.service.sysdict.SysDictService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysDictServiceImpl extends BaseService<SysDictMapper, SysDict> implements SysDictService {
    @Override
    public List<SysDict> findOptionsByCode(String dictCode){
        LambdaQueryWrapper<SysDict> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(SysDict::getDictCode,dictCode);
        queryWrapper.orderByAsc(SysDict::getSortOrder);
        return this.list(queryWrapper);
    }
}
