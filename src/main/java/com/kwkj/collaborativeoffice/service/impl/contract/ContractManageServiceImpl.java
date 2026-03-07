package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;
import com.kwkj.collaborativeoffice.enums.contract.ContractStatusEnum;
import com.kwkj.collaborativeoffice.mapper.contract.ContractApproveMapper;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractManageService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ContractManageServiceImpl extends BaseService<ContractMapper, ContractMain> implements ContractManageService {
    @Resource
    private ContractMapper contractMapper;
    @Resource
    private ContractApproveMapper contractApproveMapper;

    @Override
    // 根据用户ID和查询条件,获取合同
    public Page<ContractManageVo> findContractPageBySearch(QueryDTO query, Long userId){

        // 分页查询
        Page<ContractManageVo> page=contractMapper.selectContractPage(buildPage(query.getCurrent(),query.getSize()),query,userId);
        page.getRecords().forEach(vo->vo.setStatusDesc(ContractStatusEnum.getDescByCode(vo.getStatusCode())));

        return page;
    }
}
