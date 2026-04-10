package com.poc.action;

import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.TicketDao;
import com.poc.model.User;

public class TicketSoftDeleteAction extends ActionSupport implements SessionAware {
	private static final long serialVersionUID = 1L;
	private static final String SESSION_USER_KEY = "usuarioLogado";

	private Map<String, Object> session;
	private Long id;

	@Override
	public String execute() {
		try {
			User user = getLoggedUser();
			if (user == null) {
				addActionError("Sessao expirada. Faca login novamente.");
				return LOGIN;
			}

			if (id == null || id.longValue() <= 0L) {
				session.put("flashError", "ID invalido para exclusao logica.");
				return ERROR;
			}

			int rows = new TicketDao().softDelete(id.longValue());
			if (rows <= 0) {
				session.put("flashError", "Chamado nao encontrado ou ja excluido.");
				return ERROR;
			}

			// Soft delete: registro permanece no banco, mas fica oculto da listagem principal.
			session.put("flashMsg", "Chamado ID " + id + " excluido logicamente com sucesso.");
			return SUCCESS;
		} catch (Exception e) {
			session.put("flashError", "Erro ao excluir chamado: " + e.getMessage());
			return ERROR;
		}
	}

	private User getLoggedUser() {
		if (session == null) {
			return null;
		}
		Object value = session.get(SESSION_USER_KEY);
		if (value instanceof User) {
			return (User) value;
		}
		return null;
	}

	@Override
	public void setSession(Map<String, Object> session) {
		this.session = session;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
}
