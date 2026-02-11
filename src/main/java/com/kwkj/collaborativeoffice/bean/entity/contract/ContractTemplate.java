package com.kwkj.collaborativeoffice.bean.entity.contract;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_template")
public class ContractTemplate extends BaseBean {
    // 主键
    @TableId(type = IdType.AUTO)
    private Long id;

    // 模板名称
    @TableField("template_name")
    private String templateName;

    // 模板分类
    @TableField("category_code")
    private String categoryCode;

    // 适用范围 1-个人 2-部门 3-全司
    private Integer scope;

    // 预设内容 JSON格式
    @TableField("content_json")
    private String contentJson;
}
