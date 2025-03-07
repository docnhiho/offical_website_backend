package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.SerivceRelatedNew;
import com.example.livi.repository.SerivceRelatedNewRepository;

@Service
public class SerivceRelatedNewService {
	@Autowired
	private SerivceRelatedNewRepository serivceRelatedNewRepository;
	
	public List<SerivceRelatedNew> getAllNews() {
		return serivceRelatedNewRepository.findAll();
	}
	
	public List<SerivceRelatedNew> getAllNewsByIdAndLang(int id, String lang) {
		return serivceRelatedNewRepository.findByServiceListing_IdAndServiceListing_Lang(id, lang);
	}

	public SerivceRelatedNew getNewById(int id) {
		return serivceRelatedNewRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public SerivceRelatedNew addNew(SerivceRelatedNew serivceRelatedNew) {
		return serivceRelatedNewRepository.save(serivceRelatedNew);
	}
	
	public SerivceRelatedNew updateTechRelateNew(int id, SerivceRelatedNew serivceRelatedNew) {
		SerivceRelatedNew serivceRelatedNew2 = getNewById(id);
		if(serivceRelatedNew.getMediaList() != null) {
			serivceRelatedNew2.setMediaList(serivceRelatedNew.getMediaList());
		}
		if(serivceRelatedNew.getServiceListing() != null) {
			serivceRelatedNew2.setServiceListing(serivceRelatedNew.getServiceListing());
		}
		
		return serivceRelatedNewRepository.save(serivceRelatedNew2);

	}
	public void deleteBrand(int id) {
		if (!serivceRelatedNewRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		serivceRelatedNewRepository.deleteById(id);
	}
}
