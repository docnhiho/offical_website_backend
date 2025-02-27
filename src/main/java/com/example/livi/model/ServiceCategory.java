package com.example.livi.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name = "ServiceCategory")
public class ServiceCategory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "name")
	private String name;
	
	@Column(name = "Note")
	private String note;
	
	@Column(name = "Create_by")
	private String createBy;
	
	@Column(name = "Create_date")
	private Date createDate;
	
	@Column(name = "Lang")
	private String lang;

	public ServiceCategory() {
		super();
	}



	public ServiceCategory(int id, String name, String note, String createBy, Date createDate, String lang) {
		super();
		this.id = id;
		this.name = name;
		this.note = note;
		this.createBy = createBy;
		this.createDate = createDate;
		this.lang = lang;
	}



	public String getLang() {
		return lang;
	}



	public void setLang(String lang) {
		this.lang = lang;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public Date getcreateDate() {
		return createDate;
	}

	public void setcreateDate(Date cteateDate) {
		this.createDate = cteateDate;
	}
	
}
