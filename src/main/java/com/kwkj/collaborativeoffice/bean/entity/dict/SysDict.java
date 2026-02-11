package com.kwkj.collaborativeoffice.bean.entity.dict;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_dict")
public class SysDict extends BaseBean {
    @TableId(type = IdType.AUTO)
    private Long id;

    // 字典类型编码
    @TableField("dict_code")
    private String dictCode;
    // 展示文字
    @TableField("dict_label")
    private String dictLabel;
    // 存储值
    @TableField("dict_value")
    private String dictValue;
    // 排序
    @TableField("sort_order")
    private Integer sortOrder;

}
