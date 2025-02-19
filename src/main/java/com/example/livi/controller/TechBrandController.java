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

import com.example.livi.model.TechBrand;
import com.example.livi.service.TechBrandService;

@RestController
@RequestMapping("/techbrand")
public class TechBrandController {
	@Autowired
	private TechBrandService techBrandService;
	
	@GetMapping("")
	public List<TechBrand> getAllBrands() {
		return techBrandService.getAllBrands();
	}
	
	@GetMapping("{id}")
	public TechBrand getBrandById(@PathVariable int id) {
		return techBrandService.getBrandById(id);
	}
	@PostMapping("")
	public TechBrand addBrandType(@RequestBody TechBrand techBrand) {
		//TODO: process POST request
		return techBrandService.addBrand(techBrand);
	}
	
	@PutMapping("/{id}")
	public TechBrand updateTechBrand(@PathVariable int id, @RequestBody TechBrand techBrand) {
		return techBrandService.updateBrand(id, techBrand);
	}
	
	@DeleteMapping("/{id}")
	public void deleteClientBrand(@PathVariable int id) {
		techBrandService.deleteBrand(id);
	}
}
