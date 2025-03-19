package com.example.livi.service;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.ServiceListing;
import com.example.livi.repository.ServiceListingRepository;

@Service
public class ServiceListingService {

	@Autowired
	private ServiceListingRepository serviceListingRepository;

	public List<ServiceListing> getServiceListing() {
		return serviceListingRepository.findAll();
	}
	
    public List<Map<String, Object>> getServiceListingFillter(String lang) {
        List<Object[]> rawData = serviceListingRepository.findAllServiceListingFilter(lang);

        return rawData.stream().map(row -> {
            Map<String, Object> map = new HashMap<>();
            map.put("name", row[0]);
            map.put("description", row[1]);
            map.put("lang", row[2]);
            map.put("id", row[3]);
            map.put("link", row[4]);
            map.put("serviceId", row[5]);

            return map;
        }).collect(Collectors.toList());
    }
    
    public String getServiceNote(int id) {
    	return serviceListingRepository.findServiceListingFilter(id);
    }

	public ServiceListing getServiceListingById(int id) {
		return serviceListingRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public List<ServiceListing> getServiceByCategory(int categoryId){
		return serviceListingRepository.findByServiceCategory_Id(categoryId);
	}
	public List<ServiceListing> getServiceByLang(String lang){
		return serviceListingRepository.findByLang(lang);
	}
	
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
			if (serviceListing.getServiceNote() != null) {
				existingEntity.setServiceNote(serviceListing.getServiceNote());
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
