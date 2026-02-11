package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractTemplate;
import com.kwkj.collaborativeoffice.bean.vo.contract.TemplateTreeVo;
import com.kwkj.collaborativeoffice.mapper.contract.ContractTemplateMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractTemplateService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ConTemplateServiceImpl extends BaseService<ContractTemplateMapper, ContractTemplate> implements ContractTemplateService {
    @Resource
    public ContractTemplateMapper conTemplateMapper;

    // 获取用户的模板
    @Override
    public List<TemplateTreeVo> getUserConTemplates(Integer scope,String keyword,Long userId){
        // todo:按照权限查询 现在查询所有
        // 创建查询
        LambdaQueryWrapper<ContractTemplate> wrapper = new LambdaQueryWrapper<>();
        // 分类的查询
        wrapper.eq(ContractTemplate::getScope,scope);
        // 如果关键字不为空 就进行模糊查询
        if(StringUtils.hasText(keyword)){
            wrapper.like(ContractTemplate::getTemplateName,keyword);
        }
        // 从数据库查出 Entity 的列表
        List<ContractTemplate> templateList=this.list(wrapper);
        // 将 entity 变vo
        return toTargetList(TemplateTreeVo.class,templateList);
    }

    /**
     * 保存模板
     */
    @Override
    @Transactional
    public void saveAsTemplate(ContractSaveDTO dto){
        ContractTemplate contractTemplate=new ContractTemplate();
        contractTemplate.setTemplateName(dto.getContractName());
        // todo:范围 模板分类名称 怎么设置，保存的时候弹窗设置范围和分类吗？
        try {
            // 将整个表dto对象序列化为 JSON 字符串
            String contentJson=objectMapper.writeValueAsString(dto);
            contractTemplate.setContentJson(contentJson);
        }catch (Exception e){
            throw new RuntimeException("模板内容序列化失败",e);
        }
        // 存入数据库
        this.save(contractTemplate);
    }
}
