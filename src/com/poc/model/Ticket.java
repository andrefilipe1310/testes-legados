package com.poc.model;
import java.util.Date;

public class Ticket {
	private Long id;
	private String title;
	private String description;
	private String status;
	private String priority;
	private String category;
	private String applicantName;
	private String applicantContact;
	private String inputChannel;
	private String department;
	private String location;
	private Date createdAt;
	private Date closedAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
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

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getClosedAt() {
		return closedAt;
	}

	public void setClosedAt(Date closedAt) {
		this.closedAt = closedAt;
	}

	// Helper para interface: quando o campo "codigo" estiver vazio, usa fallback com o ID.
	public String getDisplayCode() {
		if (title != null && !title.trim().isEmpty()) {
			return title;
		}
		return id == null ? "-" : "CH-" + id;
	}
}
