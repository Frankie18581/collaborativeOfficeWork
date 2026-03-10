package com.kwkj.collaborativeoffice.listener.contract;

import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.enums.contract.ContractStatusEnum;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import jakarta.annotation.Resource;
import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Component;

@Component("approvalTaskListener")
public class ApprovalTaskListener implements TaskListener {
    @Resource
    private ContractMapper contractMapper;

    @Override
    public void notify(DelegateTask delegateTask){
        Object contractIdObj=delegateTask.getVariable("contractId");
        Object approvedObj=delegateTask.getVariable("approved");

        if(contractIdObj==null){
            return;
        }
        Long contractId=Long.valueOf(contractIdObj.toString());
        Boolean approved=approvedObj!=null ? Boolean.valueOf(approvedObj.toString()):null;

        // 更新业务表状态
        ContractMain contract = new ContractMain();
        contract.setId(contractId);
        if(Boolean.TRUE.equals(approved)){
            contract.setStatusCode(ContractStatusEnum.APPROVED.getCode());
        }else{
            contract.setStatusCode(ContractStatusEnum.REJECTED.getCode());
        }
        contractMapper.updateById(contract);
    }
}
