package com.example.livi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TechRelatedNew")
public class TechRelateNew {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Technology_ID", nullable = false)
	private TechListing techListing;
	
	@ManyToOne
	@JoinColumn(name = "MediaList_ID", nullable = false)
	private MediaList mediaList;

	public TechRelateNew() {
		super();
	}

	public TechRelateNew(int id, TechListing techListing, MediaList mediaList) {
		super();
		this.id = id;
		this.techListing = techListing;
		this.mediaList = mediaList;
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

	public MediaList getMediaList() {
		return mediaList;
	}

	public void setMediaList(MediaList mediaList) {
		this.mediaList = mediaList;
	}


}
