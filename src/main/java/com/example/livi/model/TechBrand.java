package com.example.livi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TechBrand")
public class TechBrand {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Technology_ID", nullable = false)
	private TechListing techListing;
	
	@ManyToOne
	@JoinColumn(name = "ClientBrand_ID", nullable = false)
	private ClientBrandList clientBrandList;

	public TechBrand() {
		super();
	}

	public TechBrand(int id, TechListing techListing, ClientBrandList clientBrandList) {
		super();
		this.id = id;
		this.techListing = techListing;
		this.clientBrandList = clientBrandList;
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

	public ClientBrandList getClientBrandList() {
		return clientBrandList;
	}

	public void setClientBrandList(ClientBrandList clientBrandList) {
		this.clientBrandList = clientBrandList;
	}
	
}
