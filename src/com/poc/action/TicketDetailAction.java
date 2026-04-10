package com.poc.action;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.TicketDao;
import com.poc.model.Ticket;

public class TicketDetailAction extends ActionSupport {
	private static final long serialVersionUID = 1L;

	private Long id;
	private Ticket ticket;

	@Override
	public String execute() {
		try {
			// ID eh obrigatorio para carregar o chamado detalhado.
			if (id == null || id.longValue() <= 0L) {
				addActionError("ID do chamado invalido.");
				return ERROR;
			}

			ticket = new TicketDao().findById(id.longValue());
			if (ticket == null) {
				addActionError("Chamado nao encontrado ou excluido.");
				return ERROR;
			}

			return SUCCESS;
		} catch (Exception e) {
			addActionError("Erro ao carregar detalhes do chamado: " + e.getMessage());
			return ERROR;
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Ticket getTicket() {
		return ticket;
	}
}
