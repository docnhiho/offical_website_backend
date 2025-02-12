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
@Table(name = "TechInfo")
public class TechInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(name = "Technology_ID", nullable = true)
	private TechListing techListing;
	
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

	public TechInfo() {
		super();
	}

	public TechInfo(int id, TechListing techListing, String image, String headline, String subheadline, String name,
			String description) {
		super();
		this.id = id;
		this.techListing = techListing;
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

	public TechListing getTechListing() {
		return techListing;
	}

	public void setTechListing(TechListing techListing) {
		this.techListing = techListing;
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
