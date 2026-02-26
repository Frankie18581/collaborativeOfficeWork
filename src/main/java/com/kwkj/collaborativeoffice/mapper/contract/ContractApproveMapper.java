package com.kwkj.collaborativeoffice.mapper.contract;

import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractApprovalRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContractApproveMapper extends BaseDao<ContractApprovalRecord> {
}
