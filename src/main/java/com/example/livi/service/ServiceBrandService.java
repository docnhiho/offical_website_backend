package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.ServiceBrand;
import com.example.livi.repository.ServiceBrandRepository;

@Service
public class ServiceBrandService {
	@Autowired
	private ServiceBrandRepository serviceBrandRepository;

	public List<ServiceBrand> getAllBrands() {
		return serviceBrandRepository.findAll();
	}
	
	public List<ServiceBrand> getAllBrandsById(int id) {
		return serviceBrandRepository.findByServiceListing_Id(id);
	}

	public ServiceBrand getBrandById(int id) {
		return serviceBrandRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public ServiceBrand addBrand(ServiceBrand serviceBrand) {
		return serviceBrandRepository.save(serviceBrand);
	}
	public ServiceBrand updateBrand(int id, ServiceBrand serviceBrand) {
		ServiceBrand serviceBrand2 = getBrandById(id);
		
		if(serviceBrand.getClientBrandList() != null) {
			serviceBrand2.setClientBrandList(serviceBrand.getClientBrandList());
		}
		if(serviceBrand.getServiceListing() != null) {
			serviceBrand2.setServiceListing(serviceBrand.getServiceListing());
		}

		return serviceBrandRepository.save(serviceBrand2);

	}
	public void deleteBrand(int id) {
		if (!serviceBrandRepository.existsById(id)) {
			throw new RuntimeException("Type not found with id: " + id);
		}
		serviceBrandRepository.deleteById(id);
	}
}
