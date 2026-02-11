package com.kwkj.collaborativeoffice.service.sysdict;

import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;

import java.util.List;

public interface SysDictService {
    // 根据字典类型编码 查询字典数据
    public List<SysDict> findOptionsByCode(String dictCode);
}
