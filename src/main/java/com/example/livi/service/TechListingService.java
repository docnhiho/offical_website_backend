package com.example.livi.service;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.TechListing;
import com.example.livi.repository.TechListingRepository;

@Service
public class TechListingService {

	@Autowired
	private TechListingRepository techListingRepository;
	@Autowired

	public List<TechListing> geTechListing() {
		return techListingRepository.findAll();
	}
	
    public List<Map<String, Object>> getTechListingFillter(String lang) {
        List<Object[]> rawData = techListingRepository.findAllTechListingFilter(lang);

        return rawData.stream().map(row -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", row[0]);
            map.put("description", row[1]);
            map.put("lang", row[2]);
            map.put("id", row[3]);
            map.put("link", row[4]);
            map.put("techId", row[5]);
            return map;
        }).collect(Collectors.toList());
    }
    
	public String getTechListingById(int id) {
		return techListingRepository.findTechListingFilter(id);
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
			
			if (techListing.getTechNote() != null) {
				existingEntity.setTechNote(techListing.getTechNote());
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
