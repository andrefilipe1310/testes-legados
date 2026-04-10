package com.poc.action;

import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;
import org.mindrot.jbcrypt.BCrypt;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.UserDao;
import com.poc.model.User;

public class LoginAction extends ActionSupport implements SessionAware {
	private static final long serialVersionUID = 1L;
	private static final String SESSION_USER_KEY = "usuarioLogado";

	private Map<String, Object> session;
	private String login;
	private String password;
	
	public String execute(){
		// Apenas exibe a tela de login.
		return INPUT;
	}

	public String autenticate(){
		try{
			// Validacao minima de campos obrigatorios para evitar ida desnecessaria ao banco.
			if(this.login == null || this.login.trim().isEmpty()){
				addActionError("Informe o login");
				return INPUT;
			}
			if(this.password == null || this.password.trim().isEmpty()){
				addActionError("Informe a senha");
				return INPUT;
			}

			UserDao dao = new UserDao();
			User user = dao.findByLogin(login.trim());

			// Nao diferencia usuario inexistente, inativo ou senha incorreta por seguranca.
			if(user == null || !user.isActive()){
				addActionError("Usuario ou senha invalidos");
				return INPUT;
			}
			if(!BCrypt.checkpw(password, user.getPasswordHash())){
				addActionError("Usuario ou senha invalidos");
				return INPUT;
			}

			// Persistencia do usuario autenticado na sessao HTTP.
			session.put(SESSION_USER_KEY, user);
			return SUCCESS;
		
		}catch(Exception e){
			addActionError("Erro ao autenticar: " + e.getMessage());
		}
		return INPUT;
	}
	
    @Override
    public void setSession(Map<String, Object> session) {
        this.session = session;
    }

	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
