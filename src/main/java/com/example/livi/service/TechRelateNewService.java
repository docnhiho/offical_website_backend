package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.TechRelateNew;
import com.example.livi.repository.TechRelateNewRepository;

@Service
public class TechRelateNewService {
	@Autowired
	private TechRelateNewRepository techRelateNewRepository;
	
	public List<TechRelateNew> getAllNews() {
		return techRelateNewRepository.findAll();
	}

	public List<TechRelateNew> getAllNewsByIdAndLang(int id, String lang) {
		return techRelateNewRepository.findByTechListing_IdAndTechListing_Lang(id, lang);
	}
	
	public TechRelateNew getNewById(int id) {
		return techRelateNewRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public TechRelateNew addNew(TechRelateNew techRelateNew) {
		return techRelateNewRepository.save(techRelateNew);
	}
	
	public TechRelateNew updateTechRelateNew(int id, TechRelateNew techRelateNew) {
		TechRelateNew techRelateNew2 = getNewById(id);
		
		if(techRelateNew.getMediaList() != null) {
			techRelateNew2.setMediaList(techRelateNew.getMediaList());
		}

		if(techRelateNew.getTechListing() != null) {
			techRelateNew2.setTechListing(techRelateNew.getTechListing());
		}
		
		return techRelateNewRepository.save(techRelateNew2);

	}
	public void deleteBrand(int id) {
		if (!techRelateNewRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		techRelateNewRepository.deleteById(id);
	}
}
