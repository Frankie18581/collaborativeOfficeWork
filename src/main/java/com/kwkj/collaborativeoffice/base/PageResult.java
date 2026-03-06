package com.kwkj.collaborativeoffice.base;

import lombok.Data;

import java.util.List;

@Data
public class PageResult<T> {
    /**
     * 当前页的数据列表
     */
    private List<T> list;

    /**
     * 总记录数
     */
    private long total;

    public PageResult(List<T> list, long total){
        this.list=list;
        this.total=total;
    }
}
