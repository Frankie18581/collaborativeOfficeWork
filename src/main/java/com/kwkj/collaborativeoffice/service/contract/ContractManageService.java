package com.kwkj.collaborativeoffice.service.contract;

import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;

import java.util.List;

public interface ContractManageService {
    List<ContractManageVo> getPassContract(QueryDTO query, Long userId);
}
