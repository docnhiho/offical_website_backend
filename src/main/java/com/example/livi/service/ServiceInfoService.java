package com.example.livi.service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.livi.model.ServiceInfo;

import com.example.livi.repository.ServiceRepository;

@Service
public class ServiceInfoService {
	@Autowired
	private ServiceRepository serviceRepository;
	
	public List<ServiceInfo> getAllInfos() {
		return serviceRepository.findAll();
	}
	
	public List<ServiceInfo> getAllInfosByServiceId(int id) {
		return serviceRepository.findByServiceListing_Id(id);
	}
	
	public List<ServiceInfo> getAllInfosByServiceIdAndLang(int id, String lang) {
		return serviceRepository.findByServiceListing_IdAndServiceListing_Lang(id, lang);
	}

	public ServiceInfo getInfoById(int id) {
		return serviceRepository.findById(id).orElseThrow(() -> new RuntimeException("BANNER not found"));
	}

	public ServiceInfo addInfo(ServiceInfo serviceInfo, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		serviceInfo.setImage(base64Image);

		return serviceRepository.save(serviceInfo);
	}

	public ServiceInfo updateInfo(int id, ServiceInfo serviceInfo, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<ServiceInfo> optional = serviceRepository.findById(id);
		if (optional.isPresent()) {
			ServiceInfo existingEntity = optional.get();
			if (serviceInfo.getHeadline() != null) {
				existingEntity.setHeadline(serviceInfo.getHeadline());
			}
			if (serviceInfo.getSubheadline() != null) {
				existingEntity.setSubheadline(serviceInfo.getSubheadline());
			}
			if (serviceInfo.getDescription() != null) {
				existingEntity.setDescription(serviceInfo.getDescription());
			}
			if (serviceInfo.getName() != null) {
				existingEntity.setName(serviceInfo.getName());
			}
			if (serviceInfo.getServiceListing() != null) {
				existingEntity.setServiceListing(serviceInfo.getServiceListing());
			}
			if (base64Image != null && !base64Image.equals(existingEntity.getImage())) {
				existingEntity.setImage(base64Image);
			}
			return serviceRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("HeroBanner not found with ID " + id);
		}
	}

	public void deleteInfo(int id) {
		if(!serviceRepository.existsById(id)) {
	        throw new RuntimeException("Banner not found with id: " + id);
		}
		serviceRepository.deleteById(id);
	}
}
