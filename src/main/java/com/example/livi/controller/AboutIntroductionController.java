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

import com.example.livi.model.AboutIntroduction;
import com.example.livi.service.AboutIntroductionService;

@RestController
@RequestMapping("/aboutintroduction")
public class AboutIntroductionController {
	@Autowired
	private AboutIntroductionService aboutIntroductionService;
	
	@GetMapping("")
	public List<AboutIntroduction> getAboutIntroductions() {
		return aboutIntroductionService.getAboutIntroductions();
	}
	
	@GetMapping("/lang/{lang}")
	public List<AboutIntroduction> getAboutIntroductionsbyLang(@PathVariable String lang) {
		return aboutIntroductionService.getAboutIntroductionsByLang(lang);
	}
	
	@GetMapping("/{id}")
	public AboutIntroduction getAboutIntroductionbyId(@PathVariable int id) {
		return aboutIntroductionService.getAboutIntroductionbyId(id);
	}
	
	@PostMapping("/{sessionId}")
	public AboutIntroduction addTechListing(@RequestBody AboutIntroduction aboutIntroduction, @PathVariable int sessionId) {
		return aboutIntroductionService.addAboutIntroduction(aboutIntroduction, sessionId);
	}
	
	@PutMapping("/{id}")
	public AboutIntroduction techListing(@PathVariable int id, @RequestBody AboutIntroduction aboutIntroduction) {
		//TODO: process PUT request
		
		return aboutIntroductionService.updateAboutIntroduction(id, aboutIntroduction);
	}
	
	@DeleteMapping("/{id}")
	public void deleteAboutIntroduction(@PathVariable int id) {
		aboutIntroductionService.deleteAboutIntroduction(id);
	}
}
