package com.poc.action;

import java.util.Map;

import org.apache.struts2.interceptor.SessionAware;

import com.opensymphony.xwork2.ActionSupport;
import com.poc.dao.TicketDao;
import com.poc.model.User;

public class TicketInsertAction extends ActionSupport implements SessionAware {
    private static final long serialVersionUID = 1L;
	private static final String SESSION_USER_KEY = "usuarioLogado";
	private static final int MAX_DESCRIPTION_LENGTH = 2000;

    private Map<String, Object> session;
    
	private String applicantName;
    private String applicantContact;
    private String inputChannel;
    private String department;
    private String location;
    private String category;
    private String priority;
    private String description;

	public String execute(){
		try{
			// Garante que apenas usuario logado consiga abrir chamado.
			User user = getLoggedUser();
            if(user == null){
	            	addActionError("Sessao expirada. Faca login novamente.");
            	return LOGIN;
            }

			// Valida os campos antes de tentar inserir no banco.
			if (!isValidRequest()) {
				return INPUT;
			}

			int id = new TicketDao().insert(user.getId(),
					clean(applicantName),
					clean(applicantContact),
					clean(inputChannel),
					clean(department),
					clean(location),
					clean(category),
					clean(priority),
					clean(description));

			// Flash message em sessao para ser exibida na listagem apos redirect.
			session.put("flashMsg", "Chamado criado com ID " + id);
			return SUCCESS;
		}catch(Exception e){
			addActionError("Erro ao tentar abrir o chamado: " + e.getMessage());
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

	private boolean isValidRequest() {
		boolean valid = true;
		String inputChannelValue = clean(inputChannel);
		String categoryValue = clean(category);
		String priorityValue = clean(priority);

		valid = validateRequired(applicantName, "Solicitante (nome)") && valid;
		valid = validateRequired(inputChannel, "Canal de entrada") && valid;
		valid = validateRequired(department, "Setor") && valid;
		valid = validateRequired(category, "Categoria") && valid;
		valid = validateRequired(priority, "Prioridade") && valid;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Map<String, Object> getSession() {
		return session;
	}
	
	
}
