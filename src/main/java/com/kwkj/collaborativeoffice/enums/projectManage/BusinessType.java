package com.kwkj.collaborativeoffice.enums.projectManage;

import lombok.Getter;

@Getter
public enum BusinessType {
    REQUIREMENT(0,"需求"),
    BUG(1,"缺陷"),
    TASK(2,"任务"),
    CARD(3,"看板卡片");

    private final int code;
    private final String desc;

    BusinessType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    public static String getDescByCode(int code){
        for(BusinessType type: BusinessType.values()){
            if(type.getCode()==code){
                return type.getDesc();
            }
        }
        return null;
    }
}
