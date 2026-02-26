package com.kwkj.collaborativeoffice.service.sysdict;

import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;

import java.util.List;

public interface SysDictService {
    // 根据字典类型编码 查询字典数据
    List<SysDict> findOptionsByCode(String dictCode);
    // 更新字典
    void updateDict(SysDict dict);
    // 新增字典
    void insertDict(SysDict dict);
    // 删除字典
    void deleteDict(Long id,String dictCode);
}
