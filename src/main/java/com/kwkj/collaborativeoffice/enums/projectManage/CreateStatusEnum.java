package com.kwkj.collaborativeoffice.enums.projectManage;

import lombok.Getter;

@Getter
public enum CreateStatusEnum {
    DRAFT(0,"草稿"),
    CREATED(1,"已创建");

    private final int code;
    private final String desc;

    CreateStatusEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    public static String getDescByCode(int code){
        for(CreateStatusEnum type: CreateStatusEnum.values()){
            if(type.getCode()==code){
                return type.getDesc();
            }
        }
        return null;
    }
}
