package com.kwkj.collaborativeoffice.mapper.todo;


import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.todo.Todo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TodoMapper extends BaseDao<Todo> {
}
