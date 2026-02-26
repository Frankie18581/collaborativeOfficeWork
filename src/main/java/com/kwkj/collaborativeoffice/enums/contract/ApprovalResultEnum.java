package com.kwkj.collaborativeoffice.enums.contract;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalResultEnum {
    PASS(2,"通过"),
    REJECT(3,"驳回");

    private final Integer code;
    private final String desc;
}
