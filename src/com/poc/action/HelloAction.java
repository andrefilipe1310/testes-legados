package com.poc.action;

import com.opensymphony.xwork2.ActionSupport;

public class HelloAction extends ActionSupport {
	private String message = "Olá strut 2";
	
	public String execute() {
		return SUCCESS;
	}
	
	public String getMessage() {
		return this.message;
	}
	
}
