package com.example.livi.service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.ServiceListing;
import com.example.livi.model.CTABanner;
import com.example.livi.model.Section;
import com.example.livi.repository.ServiceListingRepository;
import com.example.livi.repository.SectionRepository;

@Service
public class ServiceListingService {

	@Autowired
	private ServiceListingRepository serviceListingRepository;
	@Autowired
	private SectionRepository sessionRepository;

	public List<ServiceListing> getServiceListing() {
		return serviceListingRepository.findAll();
	}

	public ServiceListing getServiceListingById(int id) {
		return serviceListingRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

//	public ServiceListing addServiceListing(ServiceListing serviceListing, int sessionId) {
//		if (serviceListing != null) {
//			Section session = sessionRepository.findById(sessionId)
//					.orElseThrow(() -> new RuntimeException("Page not found with id: " + sessionId));
//			serviceListing.setSession(session);
//			return serviceListingRepository.save(serviceListing);
//		}
//		throw new IllegalArgumentException("Session cannot be null");
//	}
	
	public ServiceListing addServiceListing(ServiceListing serviceListing, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		serviceListing.setThumbnail(base64Image);

		return serviceListingRepository.save(serviceListing);
	}
	
//	public ServiceListing updatetServiceListing(int id, ServiceListing serviceListing) {
//		ServiceListing serviceListing2 = getServiceListingById(id);
//		if(serviceListing.getName() != null) {
//			serviceListing2.setName(serviceListing.getName());
//		}
//		if(serviceListing.getLink() != null) {
//			serviceListing2.setLink(serviceListing.getLink());
//		}
//		if(serviceListing.getDescription() != null) {
//			serviceListing2.setDescription(serviceListing.getDescription());
//		}
//		if(serviceListing.getCreateBy() != null) {
//			serviceListing2.setDescription(serviceListing.getDescription());
//		}
//		if(serviceListing.getName() != null) {
//			serviceListing2.setCreateDate(serviceListing.getCreateDate());
//		}
//		if(serviceListing.getServiceCategory() != null) {
//			serviceListing2.setServiceCategory(serviceListing.getServiceCategory());
//		}
//		if(serviceListing.getLang() != null) {
//			serviceListing2.setLang(serviceListing.getLang());
//		}
//		
//		return serviceListingRepository.save(serviceListing2);
//	}
	
	public ServiceListing updatetServiceListing(int id, ServiceListing serviceListing, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<ServiceListing> optional = serviceListingRepository.findById(id);
		if (optional.isPresent()) {
			ServiceListing existingEntity = optional.get();
			if (serviceListing.getName() != null) {
				existingEntity.setName(serviceListing.getName());
			}
			if (serviceListing.getLink() != null) {
				existingEntity.setLink(serviceListing.getLink());
			}
			if (serviceListing.getDescription() != null) {
				existingEntity.setDescription(serviceListing.getDescription());
			}
			if (serviceListing.getCreateBy() != null) {
				existingEntity.setCreateBy(serviceListing.getCreateBy());
			}
			if (serviceListing.getCreateDate() != null) {
				existingEntity.setCreateDate(serviceListing.getCreateDate());
			}
			if (serviceListing.getMenu() != null) {
				existingEntity.setMenu(serviceListing.getMenu());
			}
			if (serviceListing.getServiceCategory() != null) {
				existingEntity.setServiceCategory(serviceListing.getServiceCategory());
			}
			if (serviceListing.getLang() != null) {
				existingEntity.setLang(serviceListing.getLang());
			}
			if (base64Image != null && !base64Image.equals(existingEntity.getThumbnail())) {
				existingEntity.setThumbnail(base64Image);
			}
			return serviceListingRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("AboutAwardRecognition not found with ID " + id);
		}
	}
	
	public void deleteServiceListing(int id) {
		if(!serviceListingRepository.existsById(id)) {
	        throw new RuntimeException("Banner not found with id: " + id);
		}
		serviceListingRepository.deleteById(id);
	}
}
