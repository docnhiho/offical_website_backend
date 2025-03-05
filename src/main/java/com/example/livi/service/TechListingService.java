package com.example.livi.service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.Section;
import com.example.livi.model.ServiceListing;
import com.example.livi.model.TechListing;
import com.example.livi.repository.SectionRepository;
import com.example.livi.repository.TechListingRepository;

@Service
public class TechListingService {

	@Autowired
	private TechListingRepository techListingRepository;
	@Autowired
	private SectionRepository sessionRepository;

	public List<TechListing> geTechListing() {
		return techListingRepository.findAll();
	}

	public TechListing geTechListingById(int id) {
		return techListingRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public TechListing addListing(TechListing techListing, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		techListing.setThumbnail(base64Image);
		return techListingRepository.save(techListing);
	}
	
	public List<TechListing> getTechListingsByCategory(int id){
		return techListingRepository.findByTechnologyCategory_Id(id);
	}
	
	public List<TechListing> getTechListingsByLang(String lang){
		return techListingRepository.findByLang(lang);
	}
//	public TechListing updateTechListing(int id, TechListing techListing) {
//		TechListing techListing2 = geTechListingById(id);
//
//		if (techListing.getTechnologyName() != null) {
//			techListing2.setTechnologyName(techListing.getTechnologyName());
//		}
//
//		if (techListing.getLink() != null) {
//			techListing2.setLink(techListing.getLink());
//		}
//
//		if (techListing.getMetaDescription() != null) {
//			techListing2.setMetaDescription(techListing.getMetaDescription());
//		}
//
//		if (techListing.getCreatedBy() != null) {
//			techListing2.setCreatedBy(techListing.getCreatedBy());
//		}
//		if (techListing.getCreatedDate() != null) {
//			techListing2.setCreatedDate(techListing.getCreatedDate());
//		}
//		if (techListing.getLang() != null) {
//			techListing2.setLang(techListing.getLang());
//		}
//		if (techListing.getTechnologyCategory() != null) {
//			techListing2.setTechnologyCategory(techListing.getTechnologyCategory());
//		}
//		return techListingRepository.save(techListing2);
//	}
	
	public TechListing updateTechListing(int id, TechListing techListing, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<TechListing> optional = techListingRepository.findById(id);
		if (optional.isPresent()) {
			TechListing existingEntity = optional.get();
			if (techListing.getTechnologyName() != null) {
				existingEntity.setTechnologyName(techListing.getTechnologyName());
			}
			if (techListing.getLink() != null) {
				existingEntity.setLink(techListing.getLink());
			}
			if (techListing.getMetaDescription() != null) {
				existingEntity.setMetaDescription(techListing.getMetaDescription());
			}
			if (techListing.getCreatedBy() != null) {
				existingEntity.setCreatedBy(techListing.getCreatedBy());
			}
			if (techListing.getMenu() != null) {
				existingEntity.setMenu(techListing.getMenu());
			}
			if (techListing.getTechnologyCategory() != null) {
				existingEntity.setTechnologyCategory(techListing.getTechnologyCategory());
			}
			if (techListing.getLang() != null) {
				existingEntity.setLang(techListing.getLang());
			}
			

			if (base64Image != null && !base64Image.equals(existingEntity.getThumbnail())) {
				existingEntity.setThumbnail(base64Image);
			}
			return techListingRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("AboutAwardRecognition not found with ID " + id);
		}
	}
	
	

	public void deleteTechnologyListing(int id) {
		if (!techListingRepository.existsById(id)) {
			throw new RuntimeException("Banner not found with id: " + id);
		}
		techListingRepository.deleteById(id);
	}
}
