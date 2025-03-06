package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.AboutIntroduction;
import com.example.livi.model.Section;
import com.example.livi.repository.AboutIntroductionRepository;
import com.example.livi.repository.SectionRepository;

@Service
public class AboutIntroductionService {
	@Autowired
	private SectionRepository sessionRepository;
	@Autowired
	private AboutIntroductionRepository aboutIntroductionRepository;
	
	public List<AboutIntroduction> getAboutIntroductions(){
		return aboutIntroductionRepository.findAll();
	}
	
	public List<AboutIntroduction> getAboutIntroductionsByLang(String lang){
		return aboutIntroductionRepository.findByLang(lang);
	}
	
	public AboutIntroduction getAboutIntroductionbyId(int id) {
		return aboutIntroductionRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}
	
	
	public AboutIntroduction addAboutIntroduction(AboutIntroduction aboutIntroduction, int sessionId) {
		if (aboutIntroduction != null) {
			Section session = sessionRepository.findById(sessionId)
					.orElseThrow(() -> new RuntimeException("Page not found with id: " + sessionId));
			aboutIntroduction.setSession(session);
			return aboutIntroductionRepository.save(aboutIntroduction);
		}
		throw new IllegalArgumentException("Session cannot be null");
	}
	
	public AboutIntroduction updateAboutIntroduction(int id, AboutIntroduction aboutIntroduction) {
		AboutIntroduction aboutIntroduction2 = getAboutIntroductionbyId(id);
		
		if(aboutIntroduction.getHeadline() != null) {
			aboutIntroduction2.setHeadline(aboutIntroduction.getHeadline());
		}
		if(aboutIntroduction.getSubHeadline() != null) {
			aboutIntroduction2.setSubHeadline(aboutIntroduction.getSubHeadline());
		}		
		if(aboutIntroduction.getDescription() != null) {
			aboutIntroduction2.setDescription(aboutIntroduction.getDescription());
		}
		if(aboutIntroduction.getLang() != null) {
			aboutIntroduction2.setLang(aboutIntroduction.getLang());
		}
		return aboutIntroductionRepository.save(aboutIntroduction2);
	}

	public void deleteAboutIntroduction(int id) {
		if(!aboutIntroductionRepository.existsById(id)) {
	        throw new RuntimeException("Banner not found with id: " + id);
		}
		aboutIntroductionRepository.deleteById(id);
	}
}
