package com.kwkj.collaborativeoffice.system.todo.service;

import com.kwkj.collaborativeoffice.system.todo.dto.TodoAddDto;
import com.kwkj.collaborativeoffice.system.todo.vo.TodoDetailVo;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;

import java.util.List;

public interface TodoService {
    //获取当前用户的待办列表
    List<TodoDetailVo> getUserTodoList();
    //创建代办事项
    TodoDetailVo addTodo(TodoAddDto todoAddDto);
    //标记任务已完成/未完成
    TodoDetailVo updateTodoStatus(Long todoId, Boolean isCompleted);
}