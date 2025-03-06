package com.example.livi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.livi.model.ServiceCategory;
import com.example.livi.service.ServiceCategoryService;

@RestController
@RequestMapping("/servicecategory")
public class ServiceCategoryController {
	@Autowired
	private ServiceCategoryService serviceCategoryService;
	
	@GetMapping("")
	public List<ServiceCategory> getAllSessions() {
		return serviceCategoryService.getCategories();
	}
	
	@GetMapping("/lang/{lang}")
	public List<ServiceCategory> getAllSessionsByLang(@PathVariable String lang) {
		return serviceCategoryService.getCategoriesByLang(lang);
	}
	
	@GetMapping("{id}")
	public ServiceCategory getServiceCategorybyId(@PathVariable int id) {
		return serviceCategoryService.getCategorybyId(id);
	}
	
	@PostMapping("")
	public ServiceCategory addSession(@RequestBody ServiceCategory serviceCategory) {
		//TODO: process POST request
		return serviceCategoryService.addCategory(serviceCategory);
	}
	
	@PutMapping("/{id}")
	public ServiceCategory updateSession(@PathVariable int id, @RequestBody ServiceCategory serviceCategory) {
		return serviceCategoryService.updateCategory(id, serviceCategory);
	}
	
	@DeleteMapping("/{id}")
	public void deleteContact(@PathVariable int id) {
		serviceCategoryService.deleteCategory(id);
	}
}
