package com.kwkj.collaborativeoffice.service.todo;

import com.kwkj.collaborativeoffice.bean.dto.todo.TodoAddDto;
import com.kwkj.collaborativeoffice.bean.vo.todo.TodoDetailVo;

import java.util.List;

public interface TodoService {
    //获取当前用户的待办列表
    List<TodoDetailVo> getUserTodoList(Long userId);
    //创建代办事项
    void addTodo(TodoAddDto todoAddDto,Long userId);
    //标记任务已完成/未完成
    void updateTodoStatus(Long todoId, Boolean isCompleted,Long userid);

    //todo:删除、编辑代办 管理代办（可能完成的一星期以上的自动归档？）
}