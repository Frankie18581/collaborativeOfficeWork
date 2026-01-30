package com.kwkj.collaborativeoffice.system.todo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.mapper.TodoMapper;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoServiceImpl extends BaseService<TodoMapper, Todo> implements TodoService {

    @Resource
    private TodoMapper todoMapper;

    @Override
    public List<TodoDetailVo> getUserTodoList(Long userId) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        
        wrapper.eq(Todo::getUserId, userId);
        
        // 按优先级降序排
        wrapper.orderByDesc(Todo::getPriority)
               .orderByAsc(Todo::getDeadline);
        List<Todo> todos = todoMapper.selectList(wrapper);


        return toTargetList(TodoDetailVo.class, todos);
    }


    @Override
    @Transactional
    public Boolean addTodo(TodoAddDto todoAddDto, Long userId) {

        Todo todo = toTargetObject(Todo.class, todoAddDto);
        todo.setCreateBy(userId);
        todo.setUpdateBy(userId);
        return todoMapper.insert(todo) > 0;
    }


}