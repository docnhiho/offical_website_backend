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

import com.example.livi.model.HomeRelatedNew;
import com.example.livi.service.HomeRelatedNewService;

@RestController
@RequestMapping("/homerelatednew")
public class HomeRelatedNewController {
	@Autowired
	private HomeRelatedNewService homeRelatedNewService;
	
	@GetMapping("")
	public List<HomeRelatedNew> getAllNews() {
		return homeRelatedNewService.getAllNews();
	}
	@GetMapping("lang/{lang}")
	public List<HomeRelatedNew> getAllNewsByLang(@PathVariable String lang) {
		return homeRelatedNewService.getAllNewsByLang(lang);
	}
	
	@GetMapping("{id}")
	public HomeRelatedNew getNewById(@PathVariable int id) {
		return homeRelatedNewService.getNewById(id);
	}
	@PostMapping("")
	public HomeRelatedNew addNew(@RequestBody HomeRelatedNew homeRelatedNew) {
		//TODO: process POST request
		return homeRelatedNewService.addNew(homeRelatedNew);
	}
	
	@PutMapping("/{id}")
	public HomeRelatedNew updateNew(@PathVariable int id, @RequestBody HomeRelatedNew homeRelatedNew) {
		return homeRelatedNewService.updateTechRelateNew(id, homeRelatedNew);
	}
	
	@DeleteMapping("/{id}")
	public void deleteNew(@PathVariable int id) {
		homeRelatedNewService.deleteNew(id);
	}
}
