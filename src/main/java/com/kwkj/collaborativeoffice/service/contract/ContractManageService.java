package com.kwkj.collaborativeoffice.service.contract;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.PageResult;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;

import java.util.List;

public interface ContractManageService {

    Page<ContractManageVo> findContractPageBySearch(QueryDTO query, Long userId);
}
