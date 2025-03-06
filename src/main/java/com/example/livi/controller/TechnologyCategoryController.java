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

import com.example.livi.model.TechnologyCategory;
import com.example.livi.service.TechnologyCategoryService;

@RestController
@RequestMapping("/technologycategory")
public class TechnologyCategoryController {
	@Autowired
	private TechnologyCategoryService technologyCategoryService;
	
	@GetMapping("")
	public List<TechnologyCategory> getAllCategories() {
		return technologyCategoryService.getAllBanner();
	}
	
	@GetMapping("{id}")
	public TechnologyCategory getTechnologyCategorybyId(@PathVariable int id) {
		return technologyCategoryService.getTechnologyCategorybyId(id);
	}
	
	@GetMapping("/lang/{lang}")
	public List<TechnologyCategory> getAllCategoriesByLang(@PathVariable String lang) {
		return technologyCategoryService.getAllBannerByLang(lang);
	}
	
	@PostMapping("")
	public TechnologyCategory addTechnologyCategory(@RequestBody TechnologyCategory technologyCategory) {
		//TODO: process POST request
		return technologyCategoryService.addTechnologyCategory(technologyCategory);
	}
	
	@PutMapping("/{id}")
	public TechnologyCategory updateSession(@PathVariable int id, @RequestBody TechnologyCategory technologyCategory) {
		return technologyCategoryService.updateTechnologyCategory(id, technologyCategory);
	}
	
	@DeleteMapping("/{id}")
	public void deleteContact(@PathVariable int id) {
		technologyCategoryService.deleteTechnologyCategory(id);
	}
}
