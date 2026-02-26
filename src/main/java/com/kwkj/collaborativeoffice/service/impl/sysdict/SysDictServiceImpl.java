package com.kwkj.collaborativeoffice.service.impl.sysdict;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;
import com.kwkj.collaborativeoffice.mapper.sysdict.SysDictMapper;
import com.kwkj.collaborativeoffice.service.sysdict.SysDictService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SysDictServiceImpl extends BaseService<SysDictMapper, SysDict> implements SysDictService {

    /**
     * 查询字典列表
     * @param dictCode
     * @Cacheable 优先查Redis，没有再查MySQL，查完存入redis
     */
    @Override
    @Cacheable(cacheNames = "dictCache",key="#dictCode")
    public List<SysDict> findOptionsByCode(String dictCode){
        LambdaQueryWrapper<SysDict> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(SysDict::getDictCode,dictCode);
        queryWrapper.orderByAsc(SysDict::getSortOrder);
        return this.list(queryWrapper);
    }

    /**
     * 更新字典
     * @param dict
     * @CacheEvict 当修改字典时，直接把redis里对应的缓存删掉
     */
    @Override
    @Transactional(rollbackFor=Exception.class)
    @CacheEvict(cacheNames = "dictCache",key = "#dict.dictCode")
    public void updateDict(SysDict dict){
        this.updateById(dict);
    }

    /**
     * 新增字典
     * 新增一个字典项，原列表缓存也过期了，需删掉
     * @param dict
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "dictCode",key="#dict.dictCode")
    public void insertDict(SysDict dict){
        this.save(dict);
    }

    /**
     * 删除字典
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = "dictCode",key="#dictCode")
    public void deleteDict(Long id,String dictCode){
        this.removeById(id);
    }
}
