package com.poc.action;

import java.util.List;
import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.TicketDao;
import com.poc.model.Ticket;

public class TicketListAllAction extends ActionSupport implements SessionAware {
	private static final long serialVersionUID = 1L;

	private Map<String, Object> session;
	private List<Ticket> tickets;
	private String successMessage;
	private String errorMessage;
	
	public String execute(){
		try{
			// Carrega os chamados mais recentes para a tela de listagem.
			tickets = new TicketDao().listLatest(50);

			// Recupera e remove mensagens flash vindas de operacoes de criar/atualizar/excluir.
			if (session != null) {
				Object flashSuccess = session.remove("flashMsg");
				if (flashSuccess != null) {
					successMessage = String.valueOf(flashSuccess);
				}

				Object flashError = session.remove("flashError");
				if (flashError != null) {
					errorMessage = String.valueOf(flashError);
				}
			}

			return SUCCESS;
			
		}catch(Exception e){
			addActionError("Erro ao listar chamados: " + e.getMessage());
			return ERROR;
		}
	}

	@Override
	public void setSession(Map<String, Object> session) {
		this.session = session;
	}

	public List<Ticket> getTickets() {
		return tickets;
	}

	public String getSuccessMessage() {
		return successMessage;
	}

	public String getErrorMessage() {
		return errorMessage;
	}
}
