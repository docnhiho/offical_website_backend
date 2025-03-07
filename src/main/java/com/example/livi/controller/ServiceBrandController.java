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

import com.example.livi.model.ServiceBrand;
import com.example.livi.service.ServiceBrandService;

@RestController
@RequestMapping("/servicebrand")
public class ServiceBrandController {
	@Autowired
	private ServiceBrandService serviceBrandService;
	@GetMapping("")
	public List<ServiceBrand> getAllBrands() {
		return serviceBrandService.getAllBrands();
	}
	
	@GetMapping("search/{id}")
	public List<ServiceBrand> getAllBrandsById(@PathVariable int id) {
		return serviceBrandService.getAllBrandsById(id);
	}
	
	@GetMapping("{id}")
	public ServiceBrand getBrandById(@PathVariable int id) {
		return serviceBrandService.getBrandById(id);
	}
	@PostMapping("")
	public ServiceBrand addBrandType(@RequestBody ServiceBrand serviceBrand) {
		//TODO: process POST request
		return serviceBrandService.addBrand(serviceBrand);
	}
	
	@PutMapping("/{id}")
	public ServiceBrand updateServiceBrand(@PathVariable int id, @RequestBody ServiceBrand serviceBrand) {
		return serviceBrandService.updateBrand(id, serviceBrand);
	}
	
	@DeleteMapping("/{id}")
	public void deleteClientBrand(@PathVariable int id) {
		serviceBrandService.deleteBrand(id);
	}
}
