package com.kwkj.collaborativeoffice.system.todo.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TodoMapper extends BaseDao<Todo> {
}
