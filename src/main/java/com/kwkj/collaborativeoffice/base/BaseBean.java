package com.kwkj.collaborativeoffice.base;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class BaseBean {

    //id
    @TableId(value = "id", type = com.baomidou.mybatisplus.annotation.IdType.AUTO)
    private Long id;
    //状态(0 正常 1 删除)
    @TableLogic
    private Integer status;
    //创建人 插入时自动补充
    @TableField(fill= FieldFill.INSERT)
    private Long createBy;
    //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(fill=FieldFill.INSERT)
    private Date createTime;
    //更新人
    @TableField(fill=FieldFill.INSERT_UPDATE)
    private Long updateBy;
    //更新时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(fill=FieldFill.INSERT_UPDATE)
    private Date updateTime;
}