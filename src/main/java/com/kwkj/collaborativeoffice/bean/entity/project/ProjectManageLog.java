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

    // 内容
    @TableField("content_detail")
    private String contentDetail;

    // 业务类型 0需求 1缺陷 2任务 3看板卡片
    @TableField("business_type")
    private Integer businessType;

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
