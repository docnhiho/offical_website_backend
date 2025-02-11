package com.example.livi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ServiceKeyFeatures")
public class ServiceKeyFeatures {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Section_ID", nullable = false)
	private Section session;
	
	@ManyToOne
	@JoinColumn(name = "ServiceListing_ID", nullable = false)
	private ServiceListing serviceListing;
	
	@Column(name = "Thumbnail")
	private String thumbnail;
	
	@Column(name = "Name")
	private String name;
	
	@Column(name = "Description")
	private String Description;
	
	@Column(name = "Link")
	private String link;
	
	@Column(name = "ButtonText")
	private String buttonText;
	
	@Column(name = "Lang")
	private String lang;

	
	public ServiceKeyFeatures(int id, Section session, ServiceListing serviceListing, String thumbnail, String name,
			String description, String link, String buttonText, String lang) {
		super();
		this.id = id;
		this.session = session;
		this.serviceListing = serviceListing;
		this.thumbnail = thumbnail;
		this.name = name;
		Description = description;
		this.link = link;
		this.buttonText = buttonText;
		this.lang = lang;
	}

	public ServiceListing getServiceListing() {
		return serviceListing;
	}

	public void setServiceListing(ServiceListing serviceListing) {
		this.serviceListing = serviceListing;
	}

	public String getDescription() {
		return Description;
	}


	public void setDescription(String description) {
		Description = description;
	}


	public String getLang() {
		return lang;
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

	public ServiceKeyFeatures() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Section getSession() {
		return session;
	}

	public void setSession(Section session) {
		this.session = session;
	}

	public String getThumbnail() {
		return thumbnail;
	}

	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}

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

	public String getButtonText() {
		return buttonText;
	}

	public void setButtonText(String buttonText) {
		this.buttonText = buttonText;
	}
	
	
}
