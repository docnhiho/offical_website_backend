package com.example.livi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.sql.Date;

@Entity
@Table(name = "MediaList")
public class MediaList {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Section_ID", nullable = true)
	private Section session;
	
	@ManyToOne
	@JoinColumn(name = "Type_ID", nullable = true)
	private MediaType mediaType;
	
	@Column(name = "Title")
	private String title;
	
	@Column(name = "Link")
	private String link;
	
	@Column(name = "SuggestSession")
	private String suggestSession;
	
	@Column(name = "Lang")
	private String lang;
	
	@Column(name = "Image")
	private String image;
	
	@Column(name = "Date")
	private Date date;
	
	@Column(name = "Headline")
	private String headline;
	
	@Column(name = "Description")
	private String description;
	

	public MediaList(int id, Section session, MediaType mediaType, String title, String link, String suggestSession,
			String lang, String image, Date date, String headline, String description) {
		super();
		this.id = id;
		this.session = session;
		this.mediaType = mediaType;
		this.title = title;
		this.link = link;
		this.suggestSession = suggestSession;
		this.lang = lang;
		this.image = image;
		this.date = date;
		this.headline = headline;
		this.description = description;
	}

	public String getHeadline() {
		return headline;
	}

	public void setHeadline(String headline) {
		this.headline = headline;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public MediaList() {
		super();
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

	public MediaType getMediaType() {
		return mediaType;
	}

	public void setMediaType(MediaType mediaType) {
		this.mediaType = mediaType;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getSuggestSession() {
		return suggestSession;
	}

	public void setSuggestSession(String suggestSession) {
		this.suggestSession = suggestSession;
	}
	
	

}
