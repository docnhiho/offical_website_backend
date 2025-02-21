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

import com.example.livi.model.AboutAwardList;
import com.example.livi.service.AboutAwardListService;

@RestController
@RequestMapping("/aboutawardlist")
public class AboutAwardListController {
	@Autowired
	private AboutAwardListService aboutAwardListService;
	@GetMapping("")
	public List<AboutAwardList> getAboutAwardLists() {
		return aboutAwardListService.getAboutAwardLists();
	}
	
	@GetMapping("{id}")
	public AboutAwardList getNewById(@PathVariable int id) {
		return aboutAwardListService.getAboutAwardListById(id);
	}
	@PostMapping("")
	public AboutAwardList addAboutAwardList(@RequestBody AboutAwardList aboutAwardList) {
		//TODO: process POST request
		return aboutAwardListService.addAboutAwardList(aboutAwardList);
	}
	
	@PutMapping("/{id}")
	public AboutAwardList updateAboutAwardList(@PathVariable int id, @RequestBody AboutAwardList aboutAwardList) {
		return aboutAwardListService.updateAboutAwardList(id, aboutAwardList);
	}
	
	@DeleteMapping("/{id}")
	public void deleteAwrad(@PathVariable int id) {
		aboutAwardListService.deleteAward(id);
	}
}
