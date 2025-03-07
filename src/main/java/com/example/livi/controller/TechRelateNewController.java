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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.livi.model.TechRelateNew;
import com.example.livi.service.TechRelateNewService;

@RestController
@RequestMapping("/techrelatenew")
public class TechRelateNewController {
	@Autowired
	private TechRelateNewService techRelateNewService;
	
	@GetMapping("")
	public List<TechRelateNew> getAllNews() {
		return techRelateNewService.getAllNews();
	}
	
	@GetMapping("search")
	public List<TechRelateNew> getAllNewsByIdAndLang(@RequestParam int id, @RequestParam String lang) {
		return techRelateNewService.getAllNewsByIdAndLang(id, lang);
	}
	
	@GetMapping("{id}")
	public TechRelateNew getNewById(@PathVariable int id) {
		return techRelateNewService.getNewById(id);
	}
	@PostMapping("")
	public TechRelateNew addNew(@RequestBody TechRelateNew techRelateNew) {
		//TODO: process POST request
		return techRelateNewService.addNew(techRelateNew);
	}
	
	@PutMapping("/{id}")
	public TechRelateNew updateNew(@PathVariable int id, @RequestBody TechRelateNew techRelateNew) {
		return techRelateNewService.updateTechRelateNew(id, techRelateNew);
	}
	
	@DeleteMapping("/{id}")
	public void deleteClientBrand(@PathVariable int id) {
		techRelateNewService.deleteBrand(id);
	}
}
