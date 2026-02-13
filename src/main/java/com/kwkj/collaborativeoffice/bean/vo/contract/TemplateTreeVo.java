package com.kwkj.collaborativeoffice.bean.vo.contract;

import lombok.Data;

import java.util.List;

@Data
public class TemplateTreeVo {
    // 节点ID 也就是模板ID
    private Long id;
    // 节点显示的名称
    private String label;
    // 子节点列表 可能用不到
    private List<TemplateTreeVo> children;
    // 模板使用范围
    private Integer scope;
    // 模板分类
    private String categoryCode;
    // 标识 是文件夹/模板
    private Boolean isFolder;
    // 预设内容
    private String contentJson;

}
