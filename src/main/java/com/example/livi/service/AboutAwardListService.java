package com.example.livi.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.AboutAwardList;
import com.example.livi.repository.AboutAwardListRepository;

@Service
public class AboutAwardListService {
	@Autowired
	private AboutAwardListRepository aboutAwardListRepository;
	
	public List<AboutAwardList> getAboutAwardLists() {
		return aboutAwardListRepository.findAll();
	}

	public AboutAwardList getAboutAwardListById(int id) {
		return aboutAwardListRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public AboutAwardList addAboutAwardList(AboutAwardList aboutAwardList) {
		return aboutAwardListRepository.save(aboutAwardList);
	}
	public AboutAwardList updateAboutAwardList(int id, AboutAwardList aboutAwardList) {
		AboutAwardList aboutAwardList2 = getAboutAwardListById(id);
		if(aboutAwardList.getAboutAwardRecognition() != null) {
			aboutAwardList2.setAboutAwardRecognition(aboutAwardList.getAboutAwardRecognition());
		}
		return aboutAwardListRepository.save(aboutAwardList2);

	}
	public void deleteAward(int id) {
		if (!aboutAwardListRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		aboutAwardListRepository.deleteById(id);
	}
}
