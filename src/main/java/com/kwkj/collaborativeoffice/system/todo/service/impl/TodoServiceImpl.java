package com.kwkj.collaborativeoffice.system.todo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.exception.GlobalException;
import com.kwkj.collaborativeoffice.system.todo.dto.TodoAddDto;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.mapper.TodoMapper;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import com.kwkj.collaborativeoffice.system.todo.vo.TodoDetailVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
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
        //将to-do List 变成 todoDetailVo list
        return toTargetList(TodoDetailVo.class,todos);
    }


    @Override
    @Transactional
    public TodoDetailVo addTodo(Long userId,TodoAddDto todoAddDto) {
        //参数校验
        validateAddDto(todoAddDto);

        Todo todo = toTargetObject(Todo.class, todoAddDto);
        todo.setCreateBy(userId);
        todo.setUpdateBy(userId);
        todo.setUserId(userId);
        todo.setIsCompleted(false);

        int result=todoMapper.insert(todo);
        if(result<=0) throw new GlobalException("创建待办事项失败");
        return toTargetObject(TodoDetailVo.class,todo);
    }

    @Override
    @Transactional
    public TodoDetailVo updateTodoStatus(Long userId,Long todoId,Boolean isCompleted) {
        if(todoId==null) throw new GlobalException("待办ID不能为空");
        if(isCompleted==null) throw new GlobalException("完成状态不能为空");

        //查询待办事项
        Todo todo=todoMapper.selectById(todoId);
        if(todo==null) throw new GlobalException("待办事项不存在");
        //校验
        if(!todo.getUserId().equals(userId))
        {
            throw new GlobalException("无权修改他人的待办");
        }
        todo.setIsCompleted(isCompleted);

        int result=todoMapper.updateById(todo);
        if(result<=0) throw new GlobalException("更新状态失败");
        return toTargetObject(TodoDetailVo.class,todo);
    }

    public void validateAddDto(TodoAddDto dto) {
        if(dto==null) {
            throw new GlobalException("请求参数不能为空");
        }
        if(dto.getTitle().trim().length()>30) {
            throw new GlobalException("标题长度不能超过30字符");
        }
        if(dto.getDeadline()==null) {
            throw new GlobalException("截止时间不能空");
        }
        if(dto.getDeadline().isBefore(LocalDateTime.now())) {
            throw new GlobalException("截止时间不能早于当前时间");
        }
        if(dto.getPriority()<1 || dto.getPriority()>3) {
            throw new GlobalException("优先级错误");
        }
        if(dto.getReminderTime()!=null && dto.getReminderTime().isAfter((dto.getDeadline()))){
            throw new GlobalException("提醒时间不能晚于截止时间");
        }
    }
}