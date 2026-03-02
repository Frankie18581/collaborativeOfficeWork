package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractCollaborator;
import com.kwkj.collaborativeoffice.mapper.contract.ContractCollaboratorMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractCollaboratorService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractCollaboratorServiceImpl extends BaseService<ContractCollaboratorMapper,ContractCollaborator> implements ContractCollaboratorService {
    @Resource
    private ContractCollaboratorMapper collaboratorMapper;

    /**
     * 保存协作人
     */
    @Override
    public void saveCollaborators(Long contractId, List<Long> userIds, List<String> userNames) {
        // 先删除该合同原有的协作人
        collaboratorMapper.delete(
                new LambdaQueryWrapper<ContractCollaborator>()
                        .eq(ContractCollaborator::getContractId, contractId)
        );

        // 批量插入新的
        if (userIds != null && !userIds.isEmpty()) {
            for (int i = 0; i < userIds.size(); i++) {
                ContractCollaborator c = new ContractCollaborator();
                c.setContractId(contractId);
                c.setUserId(userIds.get(i));
                // 如果前端传了名字就用，没传就留空
                if (userNames != null && i < userNames.size()) {
                    c.setUserName(userNames.get(i));
                }
                collaboratorMapper.insert(c);
            }
        }
    }

    /**
     * 查询合同的协作人列表
     */
    @Override
    public List<ContractCollaborator> getByContractId(Long contractId) {
        return collaboratorMapper.selectList(
                new LambdaQueryWrapper<ContractCollaborator>()
                        .eq(ContractCollaborator::getContractId, contractId)
        );
    }

    /**
     * 删除合同的所有协作人
     */
    @Override
    public void deleteByContractId(Long contractId) {
        collaboratorMapper.delete(
                new LambdaQueryWrapper<ContractCollaborator>()
                        .eq(ContractCollaborator::getContractId, contractId)
        );
    }
}
