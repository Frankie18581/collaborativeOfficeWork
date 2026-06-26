package com.kwkj.collaborativeoffice.enums.projectManage;

import lombok.Getter;

@Getter
public enum CompleteStatusEnum {
    TODO(0,"代办"),
    DONE(1,"已办");

    private final int code;
    private final String desc;

    CompleteStatusEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    public static String getDescByCode(int code){
        for(CompleteStatusEnum type: CompleteStatusEnum.values()){
            if(type.getCode()==code){
                return type.getDesc();
            }
        }
        return null;
    }
}
