package com.kwkj.collaborativeoffice.exception;

import com.kwkj.collaborativeoffice.enums.HttpCode;

/**
 * 全局异常类
 */
public class GlobalException extends RuntimeException {
	private static final long serialVersionUID = -1925256568197699591L;

	private String msg;
	private int code = 500;

	public GlobalException(String msg) {
		super(msg);
		this.msg = msg;
	}

	public GlobalException(String msg, Throwable e) {
		super(msg, e);
		this.msg = msg;
	}

	public GlobalException(int code, String msg) {
		super(msg);
		this.msg = msg;
		this.code = code;
	}

	public GlobalException(int code, String msg, Throwable e) {
		super(msg, e);
		this.msg = msg;
		this.code = code;
	}

	public GlobalException(HttpCode httpCode) {
		super(httpCode.getMessage());
		this.msg = httpCode.getMessage();
		this.code = httpCode.getCode();
	}

	public GlobalException(HttpCode httpCode, String msg) {
		super(msg);
		this.msg = msg;
		this.code = httpCode.getCode();
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}
}