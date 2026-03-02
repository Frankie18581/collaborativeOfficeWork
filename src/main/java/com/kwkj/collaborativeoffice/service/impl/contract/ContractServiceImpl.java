package com.kwkj.collaborativeoffice.service.impl.contract;


import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractMain;
import com.kwkj.collaborativeoffice.bean.vo.contract.ContractDetailVo;
import com.kwkj.collaborativeoffice.mapper.contract.ContractMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractCollaboratorService;
import com.kwkj.collaborativeoffice.service.contract.ContractService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContractServiceImpl extends BaseService<ContractMapper, ContractMain> implements ContractService {
    @Resource
    private ContractCollaboratorService collaboratorService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    // 保存/更新合同草稿
    public Long saveOrUpdateDraft(ContractSaveDTO dto){
        ContractMain contractMain=new ContractMain();
        // 将 dto 属性拷贝到 entity
        BeanUtils.copyProperties(dto,contractMain);
        // 根据主键id判断是 insert 还是 update
        this.saveOrUpdate(contractMain);
        Long contractId = contractMain.getId();
        collaboratorService.saveCollaborators(
                contractId,
                dto.getCollaboratorIds(),
                dto.getCollaboratorNames()
        );

        return contractMain.getId();
    }

    @Override
    // 根据id 获取合同详情
    // 编辑草稿
    public ContractDetailVo getContractDetail(Long id){
        ContractMain contractMain=this.getById(id);
        if(contractMain==null){
//            throw new RuntimeException("获取失败");
            return null;
        }
        ContractDetailVo detailVo=new ContractDetailVo();
        BeanUtils.copyProperties(contractMain,detailVo);
        return detailVo;
    }
}
