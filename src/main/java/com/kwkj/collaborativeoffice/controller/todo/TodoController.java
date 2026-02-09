package com.kwkj.collaborativeoffice.controller.todo;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.todo.TodoAddDto;
import com.kwkj.collaborativeoffice.bean.dto.todo.TodoUpdateStatusDto;
import com.kwkj.collaborativeoffice.service.todo.TodoService;
import com.kwkj.collaborativeoffice.bean.vo.todo.TodoDetailVo;
import com.kwkj.collaborativeoffice.utils.SecurityContextUtils;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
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
    public RespBodyObj<Boolean> addTodo(@RequestBody @Valid TodoAddDto todoAddDto) {
        todoService.addTodo(todoAddDto,getUserId());
        return RespBodyObj.ok();
    }

    /**
     * 更新是否完成的状态
     * PUT /api/todo/{todoId}/status
     */
    @PutMapping("/{todoId}/status")
    public RespBodyObj<TodoDetailVo> updateTodoStatus(@PathVariable Long todoId,
                                                      @RequestBody @Valid TodoUpdateStatusDto statusDto){
        todoService.updateTodoStatus(todoId, statusDto.getIsCompleted(),getUserId());
        return RespBodyObj.ok();
    }

}
