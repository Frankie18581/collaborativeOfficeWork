package com.kwkj.collaborativeoffice.service.contract;


import com.kwkj.collaborativeoffice.bean.entity.contract.ContractCollaborator;

import java.util.List;

public interface ContractCollaboratorService{
    /** 保存某个合同的协作人 */
    void saveCollaborators(Long contractId, List<Long> userIds, List<String> userNames);

    /** 查询某个合同的协作人 */
    List<ContractCollaborator> getByContractId(Long contractId);

    /** 删除某个合同的所有协作人 */
    void deleteByContractId(Long contractId);
}
