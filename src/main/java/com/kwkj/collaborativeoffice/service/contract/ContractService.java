package com.kwkj.collaborativeoffice.service.contract;

import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractDetailVo;

public interface ContractService {
    // 保存或者更新草稿
    public void saveOrUpdateDraft(ContractSaveDTO dto);
    // 根据 id 获取合同详情
    public ContractDetailVo getContractDetail(Long id);
}
