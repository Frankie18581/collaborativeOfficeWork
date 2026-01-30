package com.kwkj.collaborativeoffice.system.todo.controller;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.enums.HttpCode;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController extends BaseController {

    @Resource
    private TodoService todoService;

    /**
     * 获取待办列表
     * GET /api/todo/list
     */
    @GetMapping("/list")
    public RespBodyObj<List<TodoDetailVo>> getList() {
        List<TodoDetailVo> list = todoService.getUserTodoList(getUserId());
        
        return RespBodyObj.ok(list);
    }

    /**
     * 新建待办
     * POST /api/todo/add
     */
    @PostMapping("/add")
    public RespBodyObj<Boolean> addTodo(@RequestBody TodoAddDto todoAddDto) {
        if (todoService.addTodo(todoAddDto,getUserId())) {
            return RespBodyObj.ok();
        } else {
            return RespBodyObj.error(HttpCode.OPERATION_FAILED.getCode(), HttpCode.OPERATION_FAILED.getMessage());
        }
        
        /*if (result) {
            return RespBodyObj.ok("创建成功");
        } else {
            return RespBodyObj.error("创建失败");
        }*/
    }
}
