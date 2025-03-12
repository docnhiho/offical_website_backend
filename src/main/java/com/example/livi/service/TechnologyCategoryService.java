package com.example.livi.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.livi.model.TechnologyCategory;
import com.example.livi.repository.TechnologyCategoryRepository;

@Service
public class TechnologyCategoryService {
	@Autowired
	private TechnologyCategoryRepository technologyCategoryRepository;
	
	public List<TechnologyCategory> getAllBanner() {
		return technologyCategoryRepository.findAll();
	}
	
	public List<TechnologyCategory> getAllBannerByLang(String lang) {
		return technologyCategoryRepository.findByLang(lang);
	}

	public TechnologyCategory getTechnologyCategorybyId(int id) {
		return technologyCategoryRepository.findById(id).orElseThrow(() -> new RuntimeException("BANNER not found"));
	}

	public TechnologyCategory addTechnologyCategory(TechnologyCategory technologyCategory) {
		return technologyCategoryRepository.save(technologyCategory);
	}

	public TechnologyCategory updateTechnologyCategory(int id, TechnologyCategory technologyCategory) {
		TechnologyCategory technologyCategory2 = getTechnologyCategorybyId(id);
		if(technologyCategory.getName() != null) {
			technologyCategory2.setName(technologyCategory.getName());
		}
		if(technologyCategory.getNote() != null) {
			technologyCategory2.setNote(technologyCategory.getNote());
		}
		if(technologyCategory.getCreateBy() != null) {
			technologyCategory2.setCreateBy(technologyCategory.getCreateBy());
		}
		if(technologyCategory.getCreateDate() != null) {
			technologyCategory2.setCreateDate(technologyCategory.getCreateDate());
		}
		if(technologyCategory.getLang() != null) {
			technologyCategory2.setLang(technologyCategory.getLang());
		}
		return technologyCategoryRepository.save(technologyCategory2);
	}

	public void deleteTechnologyCategory(int id) {
		if(!technologyCategoryRepository.existsById(id)) {
	        throw new RuntimeException("Banner not found with id: " + id);
		}
		technologyCategoryRepository.deleteById(id);
	}
}
