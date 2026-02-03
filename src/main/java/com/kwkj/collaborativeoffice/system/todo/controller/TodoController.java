package com.kwkj.collaborativeoffice.system.todo.controller;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.enums.HttpCode;
import com.kwkj.collaborativeoffice.system.todo.dto.TodoAddDto;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import com.kwkj.collaborativeoffice.system.todo.vo.TodoDetailVo;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/todo")
@Slf4j
@Validated
public class TodoController extends BaseController {

    @Resource
    private TodoService todoService;

    /**
     * 获取待办列表
     * GET /api/todo/list
     */
    @GetMapping("/list")
    public RespBodyObj<List<TodoDetailVo>> getList() {
        List<TodoDetailVo> list = todoService.getUserTodoList();
        return RespBodyObj.ok(list);
    }

    /**
     * 新建待办
     * POST /api/todo/add
     */
    @PostMapping("/add")
    public RespBodyObj<Boolean> addTodo(@RequestBody @Valid TodoAddDto todoAddDto) {
//        if (todoService.addTodo(todoAddDto) {
//            return RespBodyObj.ok();
//        } else {
//            return RespBodyObj.error(HttpCode.OPERATION_FAILED.getCode(), HttpCode.OPERATION_FAILED.getMessage());
//        }
        TodoDetailVo result=todoService.addTodo(todoAddDto);
        return RespBodyObj.ok();
        
        /*if (result) {
            return RespBodyObj.ok("创建成功");
        } else {
            return RespBodyObj.error("创建失败");
        }*/
    }
}
