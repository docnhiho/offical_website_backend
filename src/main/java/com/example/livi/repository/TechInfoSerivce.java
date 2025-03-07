package com.example.livi.repository;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.TechInfo;
@Service
public class TechInfoSerivce {
	@Autowired
	private TechInfoRepository techInfoRepository;
	
	public List<TechInfo> getAllInfos() {
		return techInfoRepository.findAll();
	}
	
	public List<TechInfo> getAllInfosByTechId(int id) {
		return techInfoRepository.findByTechListing_Id(id);
	}
	
	public List<TechInfo> getAllInfosById(int id) {
		return techInfoRepository.findByTechListing_Id(id);
	}
	
	public List<TechInfo> getAllInfosByIdAndLang(int id, String lang) {
		return techInfoRepository.findByTechListing_IdAndTechListing_Lang(id, lang);
	}

	public TechInfo getInfoById(int id) {
		return techInfoRepository.findById(id).orElseThrow(() -> new RuntimeException("BANNER not found"));
	}

	public TechInfo addInfo(TechInfo techInfo, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		techInfo.setImage(base64Image);
		return techInfoRepository.save(techInfo);
	}

	public TechInfo updateInfo(int id, TechInfo techInfo, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<TechInfo> optional = techInfoRepository.findById(id);
		if (optional.isPresent()) {
			TechInfo existingEntity = optional.get();
			if (techInfo.getHeadline() != null) {
				existingEntity.setHeadline(techInfo.getHeadline());
			}
			if (techInfo.getDescription() != null) {
				existingEntity.setDescription(techInfo.getDescription());
			}
			if (techInfo.getName() != null) {
				existingEntity.setName(techInfo.getName());
			}
			if (techInfo.getTechListing() != null) {
				existingEntity.setTechListing(techInfo.getTechListing());
			}

			if (techInfo.getSubheadline() != null) {
				existingEntity.setSubheadline(techInfo.getSubheadline());
			}

			if (base64Image != null && !base64Image.equals(existingEntity.getImage())) {
				existingEntity.setImage(base64Image);
			}
			return techInfoRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("HeroBanner not found with ID " + id);
		}
	}

	public void deleteInfo(int id) {
		if(!techInfoRepository.existsById(id)) {
	        throw new RuntimeException("Banner not found with id: " + id);
		}
		techInfoRepository.deleteById(id);
	}
}
