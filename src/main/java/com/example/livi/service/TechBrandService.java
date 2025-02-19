package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.TechBrand;
import com.example.livi.repository.TechBrandRepository;

@Service
public class TechBrandService {
	@Autowired
	private TechBrandRepository techBrandRepository;

	public List<TechBrand> getAllBrands() {
		return techBrandRepository.findAll();
	}

	public TechBrand getBrandById(int id) {
		return techBrandRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public TechBrand addBrand(TechBrand techBrand) {
		return techBrandRepository.save(techBrand);
	}
	
	public TechBrand updateBrand(int id, TechBrand techBrand) {
		TechBrand techBrand2 = getBrandById(id);
		
		if(techBrand.getClientBrandList() != null) {
			techBrand2.setClientBrandList(techBrand.getClientBrandList());
		}
		if(techBrand.getTechListing() != null) {
			techBrand2.setTechListing(techBrand.getTechListing());
		}
		return techBrandRepository.save(techBrand2);

	}
	public void deleteBrand(int id) {
		if (!techBrandRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		techBrandRepository.deleteById(id);
	}
}
