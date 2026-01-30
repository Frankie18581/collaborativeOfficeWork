package com.kwkj.collaborativeoffice.system.todo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.mapper.TodoMapper;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl extends BaseService<TodoMapper, Todo> implements TodoService {

    @Override
    public List<Todo> getUserTodoList(Long userId) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        
        wrapper.eq(Todo::getUserId, userId);
        
        // 按优先级降序排
        wrapper.orderByDesc(Todo::getPriority)
               .orderByAsc(Todo::getDeadline);

        return this.list(wrapper);
    }
}