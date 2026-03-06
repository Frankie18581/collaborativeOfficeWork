package com.kwkj.collaborativeoffice.base;

import java.io.Serializable;

public class BasePageDto implements Serializable{
	private static final long serialVersionUID = 4852490994502733939L;

	private Integer current = 1;
	/** 每页显示条数 */
	private Integer size = 10;

	public Integer getCurrent() {
		return current;
	}

	public void setCurrent(Integer current) {
		if (current == null) {
			this.current = 1;
		} else {
			this.current = current;
		}
	}

	public Integer getSize() {
		return size;
	}

	public void setSize(Integer size) {
		if (size == null) {
			this.size = 10;
		} else {
			this.size = size;
		}
	}
}


