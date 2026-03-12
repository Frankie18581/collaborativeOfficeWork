package com.kwkj.collaborativeoffice.bean.entity.sysLog;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@TableName("sys_log")
@EqualsAndHashCode(callSuper = true)
public class SysOperationLog extends BaseBean {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String module;

    @TableField("sub_module")
    private String subModule;

    @TableField("user_name")
    private String userName;

    // 操作类型，ADD DELETE EDIT
    @TableField("operation_type")
    private String operationType;

    // 关联业务ID
    @TableField("biz_id")
    private String bizId;
    // 业务标题
    @TableField("biz_title")
    private String bizTitle;
    // 内容
    @TableField("content_detail")
    private String contentDetail;

    @TableField("request_ip")
    private String requestIp;
    @TableField("request_url")
    private String requestUrl;
    @TableField("cost_time")
    private Integer costTime;
}
