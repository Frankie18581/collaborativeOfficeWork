package com.kwkj.collaborativeoffice.service.contract;


import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.vo.contract.TemplateTreeVo;

import java.util.List;

public interface ContractTemplateService{
    // 获取用户的所有合同模板
    List<TemplateTreeVo> getUserConTemplates(Integer scope,String keyword,Long userId);
    // 保存模板
    void saveAsTemplate(ContractSaveDTO dto);
}
