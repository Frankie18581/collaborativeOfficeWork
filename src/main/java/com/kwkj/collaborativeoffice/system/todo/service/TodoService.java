package com.kwkj.collaborativeoffice.system.todo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;

import java.util.List;

public interface TodoService {
    //获取当前用户的待办列表
    List<Todo> getUserTodoList(Long userId);

    Boolean addTodo(TodoAddDto todoAddDto, Long userId);
}