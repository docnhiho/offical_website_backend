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
@Table(name = "cta_banner")
public class CTABanner {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Section_ID", nullable = false)
	private Section session;
	@ManyToOne
	@JoinColumn(name = "ServiceListing_ID", nullable = false)
	private ServiceListing serviceListing;
	@Column(name = "Cover_Image")
	private String coverImage;

	@Column(name = "Lang")
	private String lang;
	public CTABanner() {
		super();
	}



	public CTABanner(int id, Section session, ServiceListing serviceListing, String coverImage, String lang) {
		super();
		this.id = id;
		this.session = session;
		this.serviceListing = serviceListing;
		this.coverImage = coverImage;
		this.lang = lang;
	}



	public ServiceListing getServiceListing() {
		return serviceListing;
	}



	public void setServiceListing(ServiceListing serviceListing) {
		this.serviceListing = serviceListing;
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

	public Section getSession() {
		return session;
	}

	public void setSession(Section session) {
		this.session = session;
	}

	public String getCoverImage() {
		return coverImage;
	}

	public void setCoverImage(String coverImage) {
		this.coverImage = coverImage;
	}
}
