package com.kwkj.collaborativeoffice.system.todo.controller;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.enums.HttpCode;
import com.kwkj.collaborativeoffice.system.todo.dto.TodoAddDto;
import com.kwkj.collaborativeoffice.system.todo.dto.TodoUpdateStatusDto;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import com.kwkj.collaborativeoffice.system.todo.vo.TodoDetailVo;
import com.kwkj.collaborativeoffice.utils.SecurityContextUtils;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
@Slf4j
@Validated
public class TodoController extends BaseController {

    @Resource
    private TodoService todoService;
//    @Resource
//    private SecurityContextUtils securityContextUtils;

    /**
     * 获取待办列表
     * GET /api/todo/list
     */
    @GetMapping("/list")
    public RespBodyObj<List<TodoDetailVo>> getList() {
        Long currentUserId=(Long) SecurityContextUtils.getPrincipal();
        List<TodoDetailVo> list = todoService.getUserTodoList(currentUserId);
        return RespBodyObj.ok(list);
    }

    /**
     * 新建待办
     * POST /api/todo/add
     */
    @PostMapping("/add")
    public RespBodyObj<Boolean> addTodo(@RequestBody @Valid TodoAddDto todoAddDto) {
        Long currentUserId=(Long) SecurityContextUtils.getPrincipal();
        TodoDetailVo result=todoService.addTodo(currentUserId,todoAddDto);
        return RespBodyObj.ok();
    }

    /**
     * 更新是否完成的状态
     * PUT /api/todo/{todoId}/status
     */
    @PutMapping("/{todoId}/status")
    public RespBodyObj<TodoDetailVo> updateTodoStatus(
            @PathVariable Long todoId,
            @RequestBody @Valid TodoUpdateStatusDto statusDto){
        Long currentUserId=(Long) SecurityContextUtils.getPrincipal();
        TodoDetailVo updateTodo=todoService.updateTodoStatus(
                currentUserId,
                todoId,
                statusDto.getIsCompleted()
        );
        return RespBodyObj.ok(updateTodo);
    }

}
