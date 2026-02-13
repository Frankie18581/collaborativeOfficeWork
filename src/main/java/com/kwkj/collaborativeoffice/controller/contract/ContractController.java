package com.kwkj.collaborativeoffice.controller.contract;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractDetailVo;
import com.kwkj.collaborativeoffice.service.contract.ContractService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contract")
public class ContractController extends BaseController {
    @Resource
    private ContractService contractService;
    /**
     * 保存合同草稿（新增或更新）
     */
    @PostMapping("/draft")
    public RespBodyObj<Long> saveDraft(@Valid @RequestBody ContractSaveDTO dto){
        Long draftId =contractService.saveOrUpdateDraft(dto);
        return RespBodyObj.ok(draftId);
    }

    /**
     * 根据ID获取合同详情，加载已存在的草稿
     */
    @GetMapping("/{id}")
    public RespBodyObj<ContractDetailVo> getContractDetail(@PathVariable Long id){
        ContractDetailVo detailVo=contractService.getContractDetail(id);
        return  RespBodyObj.ok(detailVo);
    }
}
