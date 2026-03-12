package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kwkj.collaborativeoffice.base.BaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("project_manage_log")
public class ProjectManageLog extends BaseBean {
    // 主键 ID
    @TableId(type = IdType.AUTO)
    private Long id;

    // 工作空间 ID
    @TableField("workspace_id")
    private Long workspaceId;

    // 操作类型（0-ADD,1-EDIT,2-DELETE）
    @TableField("operation_type")
    private Integer operationType;

    // 内容
    @TableField("content_detail")
    private String contentDetail;

    // 修改的文件分类名称，例如【需求】
    @TableField("doc_name")
    private String docName;

    // 修改对象类型 0-文件 1-工作空间
    @TableField("target_type")
    private Integer targetType;

    // 请求 ip
    @TableField("request_ip")
    private String requestIp;
    // 请求 url
    @TableField("request_url")
    private String requestUrl;
    // 响应时间
    @TableField("cost_time")
    private Integer costTime;
}
