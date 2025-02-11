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
@Table(name = "Service")
public class ServiceInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	
	@JoinColumn(name = "ServiceListing_ID", nullable = false)
	private ServiceListing serviceListing;
	
	@Column(name = "Image")
	private String image;
	
	@Column(name = "Headline")
	private String headline;
	
	@Column(name = "Subheadline")
	private String subheadline;
	
	@Column(name = "Name")
	private String name;
	
	@Column(name = "Description")
	private String description;

	public ServiceInfo() {
		super();
	}

	public ServiceInfo(int id, ServiceListing serviceListing, String image, String headline, String subheadline,
			String name, String description) {
		super();
		this.id = id;
		this.serviceListing = serviceListing;
		this.image = image;
		this.headline = headline;
		this.subheadline = subheadline;
		this.name = name;
		this.description = description;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public ServiceListing getServiceListing() {
		return serviceListing;
	}

	public void setServiceListing(ServiceListing serviceListing) {
		this.serviceListing = serviceListing;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getHeadline() {
		return headline;
	}

	public void setHeadline(String headline) {
		this.headline = headline;
	}

	public String getSubheadline() {
		return subheadline;
	}

	public void setSubheadline(String subheadline) {
		this.subheadline = subheadline;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
}
