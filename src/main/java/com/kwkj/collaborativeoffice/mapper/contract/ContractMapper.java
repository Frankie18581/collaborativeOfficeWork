package com.kwkj.collaborativeoffice.mapper.contract;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kwkj.collaborativeoffice.base.BaseDao;
import com.kwkj.collaborativeoffice.bean.dto.contract.QueryDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractManageVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ContractMapper extends BaseDao<ContractMain> {
    Page<ContractManageVo> selectContractPage(Page<?> page, @Param("query")QueryDTO query,@Param("userId") Long userId);
}
