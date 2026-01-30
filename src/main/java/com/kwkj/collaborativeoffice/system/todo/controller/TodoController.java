package com.kwkj.collaborativeoffice.system.todo.controller;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.system.todo.entity.Todo;
import com.kwkj.collaborativeoffice.system.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class TodoController extends BaseController {

    @Autowired
    private TodoService todoService;

    /**
     * 获取待办列表
     * GET /api/todo/list
     */
    @GetMapping("/list")
    public RespBodyObj getList() {
        Long mockUserId = 1L; 

        List<Todo> list = todoService.getUserTodoList(mockUserId);
        
        return RespBodyObj.ok(list);
    }

    /**
     * 新建待办
     * POST /api/todo/add
     */
    @PostMapping("/add")
    public RespBodyObj addTodo(@RequestBody Todo todo) {
        todo.setUserId(1L);
        boolean result = todoService.save(todo);
        
        if (result) {
            return RespBodyObj.ok("创建成功");
        } else {
            return RespBodyObj.error("创建失败");
        }
    }
}
