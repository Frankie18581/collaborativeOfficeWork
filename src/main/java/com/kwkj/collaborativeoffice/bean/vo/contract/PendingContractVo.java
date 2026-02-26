package com.kwkj.collaborativeoffice.bean.vo.contract;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PendingContractVo {
    private String taskId;
    private Long contractId;
    private String contractName;
    private String contractCode;
    private String submitterName;
    private LocalDateTime createTime;
}
