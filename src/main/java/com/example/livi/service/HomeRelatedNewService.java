package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.livi.model.HomeRelatedNew;
import com.example.livi.repository.HomeRelatedNewRepository;

@Service
public class HomeRelatedNewService {
	@Autowired
	private HomeRelatedNewRepository homeRelatedNewRepository;
	
	public List<HomeRelatedNew> getAllNews() {
		return homeRelatedNewRepository.findAll();
	}
	
	public List<HomeRelatedNew> getAllNewsByLang(String lang) {
		return homeRelatedNewRepository.findByMediaList_Lang(lang);
	}

	public HomeRelatedNew getNewById(int id) {
		return homeRelatedNewRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public HomeRelatedNew addNew(HomeRelatedNew homeRelatedNew) {
		return homeRelatedNewRepository.save(homeRelatedNew);
	}
	
	public HomeRelatedNew updateTechRelateNew(int id, HomeRelatedNew homeRelatedNew) {
		HomeRelatedNew homeRelatedNew2 = getNewById(id);
		if(homeRelatedNew.getMediaList() != null) {
			homeRelatedNew2.setMediaList(homeRelatedNew.getMediaList());
		}
		return homeRelatedNewRepository.save(homeRelatedNew2);

	}
	public void deleteNew(int id) {
		if (!homeRelatedNewRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		homeRelatedNewRepository.deleteById(id);
	}
	
}
