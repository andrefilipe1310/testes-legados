package com.poc.model;

public class User {
	
	private Integer id;
	private String login;
	private String name;
	private String passwordHash;
	private boolean isActive;
	
	
	public Integer getId() {
		return id;
	}
	public boolean isActive() {
		return isActive;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public String getName() {
		return name;
	}
	public String getLogin() {
		return login;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	
	
	
}
