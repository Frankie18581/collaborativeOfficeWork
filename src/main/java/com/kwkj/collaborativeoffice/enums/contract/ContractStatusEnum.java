package com.kwkj.collaborativeoffice.enums.contract;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ContractStatusEnum {
    DRAFT(0,"草稿"),
    PENDING(1,"待审批"),
    APPROVED(2,"已通过"),
    REJECTED(3,"已驳回");

    private final Integer code;
    private final String desc;
}
