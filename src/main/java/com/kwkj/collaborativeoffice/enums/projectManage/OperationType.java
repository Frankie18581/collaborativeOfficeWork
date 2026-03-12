package com.kwkj.collaborativeoffice.enums.projectManage;

import lombok.Getter;

@Getter
public enum OperationType {
    ADD(0,"新建"),
    EDIT(1,"修改"),
    DELETE(2,"删除");

    private final int code;
    private final String desc;

    OperationType(int code,String desc) {
        this.code = code;
        this.desc = desc;
    }
    public static String getDescByCode(int code){
        for(OperationType type:OperationType.values()){
            if(type.getCode()==code){
                return type.getDesc();
            }
        }
        return null;
    }
}
