package com.poc.action;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.util.Db;

public class HealthDbAction extends ActionSupport {
	private String message;
	
	@Override
	public String execute() {
		
		try(Connection c = Db.getConnection();Statement st = c.createStatement(); ResultSet rs = st.executeQuery("select version()")){
			rs.next();
			message = "Ok - Conectou."+rs.getString(1);
			return SUCCESS;
		}catch(Exception e){
			message = "Erro ao conectar: "+e.toString();
			return ERROR;
		}
	}
	public String getMessage() {
		return this.message;
	}
}
