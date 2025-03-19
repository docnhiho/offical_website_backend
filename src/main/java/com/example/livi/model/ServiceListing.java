package com.example.livi.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ServiceListing")
public class ServiceListing {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
//	@ManyToOne
//	@JoinColumn(name = "Section_ID", nullable = false)
//	private Section session;
//	
	@ManyToOne
	@JoinColumn(name = "Category_ID", nullable = false)
	private ServiceCategory serviceCategory;
	
	@Column(name = "Service_Name")
	private String name;
	
	@Column(name = "Link")
	private String link;
	
	@Column(name = "Description")
	private String description;
	
	@Column(name = "Create_By")
	private String createBy;
	
	@Column(name = "Create_Date")
	private Date createDate;
	
	@Column(name = "Lang")
	private String lang;
	
	@Column(name = "Thumbnail")
	private String thumbnail;
	
	@Column(name = "Menu")
	private String menu;
	
	@Column(name = "Service_Note")
	private String serviceNote;



	public ServiceListing(int id, ServiceCategory serviceCategory, String name, String link, String description,
			String createBy, Date createDate, String lang, String thumbnail, String menu, String serviceNote) {
		super();
		this.id = id;
		this.serviceCategory = serviceCategory;
		this.name = name;
		this.link = link;
		this.description = description;
		this.createBy = createBy;
		this.createDate = createDate;
		this.lang = lang;
		this.thumbnail = thumbnail;
		this.menu = menu;
		this.serviceNote = serviceNote;
	}

	
	public String getServiceNote() {
		return serviceNote;
	}


	public void setServiceNote(String serviceNote) {
		this.serviceNote = serviceNote;
	}


	public String getThumbnail() {
		return thumbnail;
	}

	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}

	public String getMenu() {
		return menu;
	}

	public void setMenu(String menu) {
		this.menu = menu;
	}

	public ServiceCategory getServiceCategory() {
		return serviceCategory;
	}

	public void setServiceCategory(ServiceCategory serviceCategory) {
		this.serviceCategory = serviceCategory;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getLang() {
		return lang;
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

	public ServiceListing() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
//
//	public Section getSession() {
//		return session;
//	}
//
//	public void setSession(Section session) {
//		this.session = session;
//	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}


	
	
}
