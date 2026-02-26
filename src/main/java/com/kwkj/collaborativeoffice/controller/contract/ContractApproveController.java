package com.kwkj.collaborativeoffice.controller.contract;

import com.kwkj.collaborativeoffice.base.BaseController;
import com.kwkj.collaborativeoffice.base.RespBodyObj;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractApproveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ApprovalPageDetailVo;
import com.kwkj.collaborativeoffice.bean.vo.contract.PendingContractVo;
import com.kwkj.collaborativeoffice.service.contract.ContractApproveService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contract/approve")
public class ContractApproveController extends BaseController {
    @Resource
    private ContractApproveService approveService;
    /**
     * 提交合同给审批 post /api/contract/approve/submit/{contractId}
     */
    @PostMapping("/submit/{contractId}")
    public RespBodyObj<Void> submitApproval(@PathVariable Long contractId){
        approveService.submitApproval(contractId,getUserId());
        return RespBodyObj.ok();
    }

    /**
     * 获取待审批列表
     * get /api/contract/approve/pending/list
     */
    @GetMapping("/pending/list")
    public RespBodyObj<List<PendingContractVo>> getPendingList(){
        List<PendingContractVo> list=approveService.getPendingList(getUserId());
        return RespBodyObj.ok(list);
    }

    /**
     * 获取审批合同详情
     * get /api/contract/approve/detail/{contractId}
     */
    @GetMapping("/detail/{contractId}")
    public RespBodyObj<ApprovalPageDetailVo> getApprovalContractDetail(@PathVariable Long contractId){
        ApprovalPageDetailVo detail=approveService.getApprovalContractDetail(contractId);
        return RespBodyObj.ok(detail);
    }

    /**
     * 提交审批结果
     * post /api/contract/approve/result
     */
    @PostMapping("/result")
    public RespBodyObj<Void> submitApproveResult(@Validated @RequestBody ContractApproveDTO dto){
        String currentUserName="张三";
        approveService.submitApproveResult(dto,currentUserName,getUserId());
        return RespBodyObj.ok();
    }
}
