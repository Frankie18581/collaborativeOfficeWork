package com.kwkj.collaborativeoffice.service.impl.contract;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kwkj.collaborativeoffice.base.BaseService;
import com.kwkj.collaborativeoffice.bean.dto.contract.ContractSaveDTO;
import com.kwkj.collaborativeoffice.bean.entity.contract.ContractTemplate;
import com.kwkj.collaborativeoffice.bean.entity.dict.SysDict;
import com.kwkj.collaborativeoffice.bean.vo.contract.TemplateTreeVo;
import com.kwkj.collaborativeoffice.mapper.contract.ContractTemplateMapper;
import com.kwkj.collaborativeoffice.service.contract.ContractTemplateService;
import com.kwkj.collaborativeoffice.service.sysdict.SysDictService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConTemplateServiceImpl extends BaseService<ContractTemplateMapper, ContractTemplate> implements ContractTemplateService {
    @Resource
    public ContractTemplateMapper conTemplateMapper;
    @Resource
    private SysDictService sysDictService;

    // 辅助方法：转换为模板节点
    private TemplateTreeVo convertToVo(ContractTemplate t) {
        TemplateTreeVo vo = new TemplateTreeVo();
        vo.setId(t.getId());
        vo.setLabel(t.getTemplateName());
        vo.setIsFolder(false);
        vo.setScope(t.getScope());
        vo.setCategoryCode(t.getCategoryCode());
        vo.setContentJson(t.getContentJson());
        return vo;
    }

    // 辅助方法：创建文件夹节点
    private TemplateTreeVo createFolderVo(Long id, String label, String code, List<TemplateTreeVo> children) {
        TemplateTreeVo folder = new TemplateTreeVo();
        folder.setId(id);
        folder.setLabel(label);
        folder.setIsFolder(true);
        folder.setCategoryCode(code);
        folder.setChildren(children);
        return folder;
    }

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
        List<ContractTemplate> templateList=conTemplateMapper.selectList(wrapper);

        // 查出所有的分类字典（文件夹标题来源）
        List<SysDict> categories=sysDictService.findOptionsByCode("CONTRACT_CATEGORY");
        // 组装树形结构
        List<TemplateTreeVo> tree=new ArrayList<>();
        // 处理有分类的模板
        for (SysDict dict : categories) {
            List<TemplateTreeVo> children = templateList.stream()
                    .filter(t -> dict.getDictValue().equals(t.getCategoryCode()))
                    .map(this::convertToVo)
                    .collect(Collectors.toList());

            if (!children.isEmpty()) {
                tree.add(createFolderVo(-dict.getId(), dict.getDictLabel(), dict.getDictValue(), children));
            }
        }

        // 处理“未分类” (NONE) 的模板
        List<TemplateTreeVo> noneChildren = templateList.stream()
                .filter(t -> "NONE".equals(t.getCategoryCode()) || !StringUtils.hasText(t.getCategoryCode()))
                .map(this::convertToVo)
                .collect(Collectors.toList());

        if (!noneChildren.isEmpty()) {
            // 使用固定的虚拟ID -99L 避免冲突
            tree.add(createFolderVo(-99L, "未分类", "NONE", noneChildren));
        }
        // todo:处理没有分类的模板
        return tree;
    }

    /**
     * 保存模板
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAsTemplate(ContractSaveDTO dto){
        ContractTemplate contractTemplate=new ContractTemplate();

        contractTemplate.setTemplateName(dto.getContractName());
        contractTemplate.setScope(dto.getScope());
        contractTemplate.setCategoryCode(dto.getCategoryCode()== null ? "NONE" : dto.getCategoryCode());
        try {
             // 将整个表dto对象序列化为 JSON 字符串
            String contentJson=objectMapper.writeValueAsString(dto);
            contractTemplate.setContentJson(contentJson);
            System.out.println("序列化后的内容："+contentJson);
        }catch (Exception e){
            throw new RuntimeException("模板内容序列化失败",e);
        }
        // 存入数据库
        this.save(contractTemplate);
    }
}
