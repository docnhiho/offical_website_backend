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

import com.example.livi.model.SerivceRelatedNew;
import com.example.livi.service.SerivceRelatedNewService;

@RestController
@RequestMapping("/servicerelatednew")
public class SerivceRelatedNewController {
	@Autowired
	private SerivceRelatedNewService serivceRelatedNewService;
	
	@GetMapping("")
	public List<SerivceRelatedNew> getAllNews() {
		return serivceRelatedNewService.getAllNews();
	}
	
	@GetMapping("search")
	public List<SerivceRelatedNew> getAllNewsByIdAndLang(@RequestParam int id, @RequestParam String lang) {
		return serivceRelatedNewService.getAllNewsByIdAndLang(id, lang);
	}
	
	@GetMapping("{id}")
	public SerivceRelatedNew getNewById(@PathVariable int id) {
		return serivceRelatedNewService.getNewById(id);
	}
	@PostMapping("")
	public SerivceRelatedNew addNew(@RequestBody SerivceRelatedNew serivceRelatedNew) {
		//TODO: process POST request
		return serivceRelatedNewService.addNew(serivceRelatedNew);
	}
	
	@PutMapping("/{id}")
	public SerivceRelatedNew updateNew(@PathVariable int id, @RequestBody SerivceRelatedNew serivceRelatedNew) {
		return serivceRelatedNewService.updateTechRelateNew(id, serivceRelatedNew);
	}
	
	@DeleteMapping("/{id}")
	public void deleteClientBrand(@PathVariable int id) {
		serivceRelatedNewService.deleteBrand(id);
	}
}
