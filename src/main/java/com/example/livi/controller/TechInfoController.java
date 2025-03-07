package com.example.livi.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.livi.model.TechInfo;
import com.example.livi.model.TechListing;
import com.example.livi.repository.TechInfoSerivce;

@RestController
@RequestMapping("/techinfo")
public class TechInfoController {
	@Autowired
	private TechInfoSerivce techInfoSerivce;
	
	@GetMapping("")
	public List<TechInfo> getallInfos() {
		return techInfoSerivce.getAllInfos();
	}
	
	@GetMapping("search/{id}")
	public List<TechInfo> getallInfosById(@PathVariable int id) {
		return techInfoSerivce.getAllInfosByTechId(id);
	}
	
	@GetMapping("search")
	public List<TechInfo> getallInfosByIdAndLang(@RequestParam int id, @RequestParam String lang) {
		return techInfoSerivce.getAllInfosByIdAndLang(id, lang);
	}
	
	@GetMapping("/{id}")
	public TechInfo getInfobyId(@PathVariable int id) {
		return techInfoSerivce.getInfoById(id);
	}
	
	@PostMapping("")
	public ResponseEntity<?> add(
			@RequestParam(value =  "image", required = false) MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadline", required = false) String subheadline,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value =  "Technology_ID", required = false) TechListing Technology_ID
			) throws IOException {
		try {
			byte[] fileBytes = image.getBytes();
			TechInfo techInfo = new TechInfo();
			techInfo.setHeadline(headline);
			techInfo.setDescription(description);
			techInfo.setSubheadline(subheadline);
			techInfo.setName(name);
			techInfo.setTechListing(Technology_ID);
			TechInfo savedEntity = techInfoSerivce.addInfo(techInfo,fileBytes);

			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> update(
			@RequestParam(value =  "image", required = false) MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadline", required = false) String subheadline,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value =  "Technology_ID", required = false) TechListing Technology_ID,
			@PathVariable int id) throws IOException {
		try {
			byte[] fileBytes = null;
			if (image != null) {
				fileBytes = image.getBytes();
			}
			TechInfo techInfo = new TechInfo();
			techInfo.setHeadline(headline);
			techInfo.setDescription(description);
			techInfo.setSubheadline(subheadline);
			techInfo.setName(name);
			techInfo.setTechListing(Technology_ID);
			TechInfo updatedEntity = techInfoSerivce.updateInfo(id, techInfo, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteInfo(@PathVariable int id) {
		techInfoSerivce.deleteInfo(id);
	}
}
