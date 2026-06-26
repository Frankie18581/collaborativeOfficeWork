package com.kwkj.collaborativeoffice.bean.entity.project;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("work_item_attachments")
public class WorkItemAttachments {
    @TableId(type = IdType.AUTO)
    private Long id;

    //状态(0 正常 1 删除)
    @TableLogic
    private Integer status;

    @TableField("work_item_id")
    private Long workItemId;

    @TableField("file_name")
    private String fileName;

    @TableField("file_url")
    private String fileUrl;

    @TableField("file_type")
    private String fileType;

    @TableField("file_size")
    private Long fileSize;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(fill=FieldFill.INSERT)
    private Date createTime;
}
