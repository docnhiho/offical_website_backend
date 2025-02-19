package com.example.livi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "SerivceRelatedNew")
public class SerivceRelatedNew {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Service_ID", nullable = false)
	private ServiceListing serviceListing;
	
	@ManyToOne
	@JoinColumn(name = "MediaList_ID", nullable = false)
	private MediaList mediaList;

	public SerivceRelatedNew() {
		super();
	}

	public SerivceRelatedNew(int id, ServiceListing serviceListing, MediaList mediaList) {
		super();
		this.id = id;
		this.serviceListing = serviceListing;
		this.mediaList = mediaList;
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

	public MediaList getMediaList() {
		return mediaList;
	}

	public void setMediaList(MediaList mediaList) {
		this.mediaList = mediaList;
	}
	
}
