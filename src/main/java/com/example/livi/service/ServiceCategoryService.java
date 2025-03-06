package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.ServiceCategory;
import com.example.livi.repository.ServiceCategoryRepository;

@Service

public class ServiceCategoryService {
	@Autowired
	private ServiceCategoryRepository serviceCategoryRepository;
	
	public List<ServiceCategory> getCategories(){
		return serviceCategoryRepository.findAll();
	}
	
	public List<ServiceCategory> getCategoriesByLang(String lang){
		return serviceCategoryRepository.findByLang(lang);
	}
	
	public ServiceCategory getCategorybyId(int id) {
		return serviceCategoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}
	
	public ServiceCategory addCategory(ServiceCategory serviceCategory) {
		return serviceCategoryRepository.save(serviceCategory);
	}
	
	public ServiceCategory updateCategory(int id, ServiceCategory serviceCategory) {
		ServiceCategory serviceCategory2 = getCategorybyId(id);
		if(serviceCategory.getName() != null) {
			serviceCategory2.setName(serviceCategory.getName());
		}
		if(serviceCategory.getNote() != null) {
			serviceCategory2.setNote(serviceCategory.getNote());
		}
		if(serviceCategory.getCreateBy() != null) {
			serviceCategory2.setCreateBy(serviceCategory.getCreateBy());
		}
		if(serviceCategory.getcreateDate() != null) {
			serviceCategory2.setcreateDate(serviceCategory.getcreateDate());
		}
		if(serviceCategory.getLang() != null) {
			serviceCategory2.setLang(serviceCategory.getLang());
		}
		return serviceCategoryRepository.save(serviceCategory2);
	}
	
	public void deleteCategory(int id) {
		if(!serviceCategoryRepository.existsById(id)) {
	        throw new RuntimeException("Contact not found with id: " + id);
		}
		serviceCategoryRepository.deleteById(id);
	}
}
