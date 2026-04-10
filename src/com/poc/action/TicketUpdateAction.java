package com.poc.action;

import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.TicketDao;
import com.poc.model.Ticket;
import com.poc.model.User;

public class TicketUpdateAction extends ActionSupport implements SessionAware {
	private static final long serialVersionUID = 1L;
	private static final String SESSION_USER_KEY = "usuarioLogado";
	private static final int MAX_DESCRIPTION_LENGTH = 2000;

	private Map<String, Object> session;

	private Long id;
	private Ticket ticket;

	private String applicantName;
	private String applicantContact;
	private String inputChannel;
	private String department;
	private String location;
	private String category;
	private String priority;
	private String status;
	private String description;

	// Carrega os dados atuais no formulario de edicao.
	public String edit() {
		try {
			if (id == null || id.longValue() <= 0L) {
				addActionError("ID do chamado invalido para edicao.");
				return ERROR;
			}

			ticket = new TicketDao().findById(id.longValue());
			if (ticket == null) {
				addActionError("Chamado nao encontrado ou excluido.");
				return ERROR;
			}

			mapTicketToForm(ticket);
			return INPUT;
		} catch (Exception e) {
			addActionError("Erro ao carregar chamado para edicao: " + e.getMessage());
			return ERROR;
		}
	}

	// Persiste as alteracoes feitas no formulario.
	public String update() {
		try {
			User user = getLoggedUser();
			if (user == null) {
				addActionError("Sessao expirada. Faca login novamente.");
				return LOGIN;
			}

			if (id == null || id.longValue() <= 0L) {
				addActionError("ID do chamado invalido para atualizacao.");
				return INPUT;
			}

			if (!isValidRequest()) {
				return INPUT;
			}

			int rows = new TicketDao().update(
					id.longValue(),
					clean(applicantName),
					clean(applicantContact),
					clean(inputChannel),
					clean(department),
					clean(location),
					clean(category),
					clean(priority),
					clean(description),
					clean(status));

			if (rows <= 0) {
				addActionError("Chamado nao encontrado ou excluido. Nao foi possivel atualizar.");
				return ERROR;
			}

			session.put("flashMsg", "Chamado ID " + id + " atualizado com sucesso.");
			return SUCCESS;
		} catch (Exception e) {
			addActionError("Erro ao atualizar chamado: " + e.getMessage());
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

	private void mapTicketToForm(Ticket source) {
		applicantName = source.getApplicantName();
		applicantContact = source.getApplicantContact();
		inputChannel = source.getInputChannel();
		department = source.getDepartment();
		location = source.getLocation();
		category = source.getCategory();
		priority = source.getPriority();
		description = source.getDescription();
		status = source.getStatus();
	}

	private boolean isValidRequest() {
		boolean valid = true;
		String inputChannelValue = clean(inputChannel);
		String categoryValue = clean(category);
		String priorityValue = clean(priority);
		String statusValue = clean(status);

		valid = validateRequired(applicantName, "Solicitante (nome)") && valid;
		valid = validateRequired(inputChannel, "Canal de entrada") && valid;
		valid = validateRequired(department, "Setor") && valid;
		valid = validateRequired(category, "Categoria") && valid;
		valid = validateRequired(priority, "Prioridade") && valid;
		valid = validateRequired(status, "Status") && valid;
		valid = validateRequired(description, "Descricao") && valid;

		if (inputChannelValue != null && !isAllowedValue(inputChannelValue, "TELEFONE", "WHATSAPP", "PRESENCIAL")) {
			addActionError("Canal de entrada invalido.");
			valid = false;
		}

		if (categoryValue != null && !isAllowedValue(categoryValue, "INTERNET", "IMPRESSORA", "SISTEMA", "COMPUTADOR", "OUTROS")) {
			addActionError("Categoria invalida.");
			valid = false;
		}

		if (priorityValue != null && !isAllowedValue(priorityValue, "BAIXA", "MEDIA", "ALTA")) {
			addActionError("Prioridade invalida.");
			valid = false;
		}

		if (statusValue != null && !isAllowedValue(statusValue, "ABERTO", "EM_ANDAMENTO", "RESOLVIDO")) {
			addActionError("Status invalido.");
			valid = false;
		}

		String descriptionValue = clean(description);
		if (descriptionValue != null && descriptionValue.length() > MAX_DESCRIPTION_LENGTH) {
			addActionError("Descricao muito longa. Limite de " + MAX_DESCRIPTION_LENGTH + " caracteres.");
			valid = false;
		}

		return valid;
	}

	private boolean validateRequired(String value, String fieldName) {
		if (value == null || value.trim().isEmpty()) {
			addActionError("Campo obrigatorio: " + fieldName + ".");
			return false;
		}
		return true;
	}

	private boolean isAllowedValue(String value, String... allowedValues) {
		String cleanedValue = clean(value);
		if (cleanedValue == null) {
			return false;
		}
		for (String allowed : allowedValues) {
			if (allowed.equals(cleanedValue)) {
				return true;
			}
		}
		return false;
	}

	private String clean(String value) {
		return value == null ? null : value.trim();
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

	public Ticket getTicket() {
		return ticket;
	}

	public String getApplicantName() {
		return applicantName;
	}

	public void setApplicantName(String applicantName) {
		this.applicantName = applicantName;
	}

	public String getApplicantContact() {
		return applicantContact;
	}

	public void setApplicantContact(String applicantContact) {
		this.applicantContact = applicantContact;
	}

	public String getInputChannel() {
		return inputChannel;
	}

	public void setInputChannel(String inputChannel) {
		this.inputChannel = inputChannel;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
