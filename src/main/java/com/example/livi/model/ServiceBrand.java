package com.example.livi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ServiceBrand")
public class ServiceBrand {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Service_ID", nullable = false)
	private ServiceListing serviceListing;
	
	@ManyToOne
	@JoinColumn(name = "ClientBrand_ID", nullable = false)
	private ClientBrandList clientBrandList;

	public ServiceBrand() {
		super();
	}

	public ServiceBrand(int id, ServiceListing serviceListing, ClientBrandList clientBrandList) {
		super();
		this.id = id;
		this.serviceListing = serviceListing;
		this.clientBrandList = clientBrandList;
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

	public ClientBrandList getClientBrandList() {
		return clientBrandList;
	}

	public void setClientBrandList(ClientBrandList clientBrandList) {
		this.clientBrandList = clientBrandList;
	}
	
}
