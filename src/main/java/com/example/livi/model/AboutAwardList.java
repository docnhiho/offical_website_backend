package com.example.livi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "AboutAwardList")
public class AboutAwardList {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name = "Award_ID", nullable = true)
	private AboutAwardRecognition aboutAwardRecognition;

	public AboutAwardList(int id, AboutAwardRecognition aboutAwardRecognition) {
		super();
		this.id = id;
		this.aboutAwardRecognition = aboutAwardRecognition;
	}

	public AboutAwardList() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public AboutAwardRecognition getAboutAwardRecognition() {
		return aboutAwardRecognition;
	}

	public void setAboutAwardRecognition(AboutAwardRecognition aboutAwardRecognition) {
		this.aboutAwardRecognition = aboutAwardRecognition;
	}
	
}
