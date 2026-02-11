package com.kwkj.collaborativeoffice.controller.contract;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.TemplateTreeVo;
import com.kwkj.collaborativeoffice.service.contract.ContractTemplateService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contract/template")
@Valid
public class ContractTemplateController extends BaseController {
    @Resource
    private ContractTemplateService conTemplateService;

    /**
     * 获取左侧的模板树
     * GET /api/contract/template/userTemplates
     * scope适用范围1-个人 2-部门 3-全司
     * keyword 搜索关键字
     */
    @GetMapping("/userTemplates")
    public RespBodyObj<List<TemplateTreeVo>> getUserConTemplates(
            @RequestParam Integer scope,
            @RequestParam(required = false) String keyword){
        List<TemplateTreeVo> tree= conTemplateService.getUserConTemplates(scope,keyword,getUserId());
        return RespBodyObj.ok(tree);
    }

    /**
     * 将当前表单内容另存为模板
     * 表单结构一样 这里复用合同保存的ContractSaveDTO
     * post /saveAsTemplate
     */
    @PostMapping("/saveAsTemplate")
    public RespBodyObj<Boolean> saveAsTemplate(@Valid @RequestBody ContractSaveDTO dto){
        conTemplateService.saveAsTemplate(dto);
        return RespBodyObj.ok();
    }
}
