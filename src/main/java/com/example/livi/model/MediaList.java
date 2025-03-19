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
	
	@Column(name = "SuggVideo")
	private Boolean suggVideo;
	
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
	
	@Column(name = "SuggBlog")
	private Boolean suggBlog;
	
	@Column(name = "HotSearch")
	private Boolean hotSearch;

	@Column(name = "Dropdown_Menu")
	private String dropDownMenu;
	
	@Column(name = "Media_Note")
	private String mediaNote;
	

	public MediaList(int id, Section session, MediaType mediaType, String title, String link, Boolean suggVideo,
			String lang, String image, Date date, String headline, String description, Boolean suggBlog,
			Boolean hotSearch, String dropDownMenu, String mediaNote) {
		super();
		this.id = id;
		this.session = session;
		this.mediaType = mediaType;
		this.title = title;
		this.link = link;
		this.suggVideo = suggVideo;
		this.lang = lang;
		this.image = image;
		this.date = date;
		this.headline = headline;
		this.description = description;
		this.suggBlog = suggBlog;
		this.hotSearch = hotSearch;
		this.dropDownMenu = dropDownMenu;
		this.mediaNote = mediaNote;
	}
	

	public String getDropDownMenu() {
		return dropDownMenu;
	}


	public String getMediaNote() {
		return mediaNote;
	}


	public void setMediaNote(String mediaNote) {
		this.mediaNote = mediaNote;
	}


	public void setDropDownMenu(String dropDownMenu) {
		this.dropDownMenu = dropDownMenu;
	}


	public Boolean getSuggVideo() {
		return suggVideo;
	}

	public void setSuggVideo(Boolean suggVideo) {
		this.suggVideo = suggVideo;
	}

	public Boolean getSuggBlog() {
		return suggBlog;
	}

	public void setSuggBlog(Boolean suggBlog) {
		this.suggBlog = suggBlog;
	}

	public Boolean getHotSearch() {
		return hotSearch;
	}

	public void setHotSearch(Boolean hotSearch) {
		this.hotSearch = hotSearch;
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

	
	

}
