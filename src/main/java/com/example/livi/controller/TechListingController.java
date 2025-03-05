package com.example.livi.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.livi.model.ServiceCategory;
import com.example.livi.model.ServiceListing;
import com.example.livi.model.TechListing;
import com.example.livi.model.TechnologyCategory;
import com.example.livi.repository.TechListingRepository;
import com.example.livi.service.TechListingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/techlisting")
public class TechListingController {

	@Autowired
	private TechListingService techListingService;
	
	@GetMapping("")
	public List<TechListing> geTechListings() {
		return techListingService.geTechListing();
	}
	
	@GetMapping("/{id}")
	public TechListing geTechListingById(@PathVariable int id) {
		return techListingService.geTechListingById(id);
	}
	
	@GetMapping("/category/{id}")
	public List<TechListing>getTechListingsByCategory(@PathVariable int id){
		return techListingService.getTechListingsByCategory(id);
	}
	@GetMapping("/lang/{lang}")
	public List<TechListing>getTechListingsByLang(@PathVariable String lang){
		return techListingService.getTechListingsByLang(lang);
	}
	
//	@PostMapping("/{sessionId}")
//	public TechListing addTechListing(@RequestBody TechListing techListing, @PathVariable int sessionId) {
//		return techListingService.addListing(techListing, sessionId);
//	}
//	
//	@PutMapping("/{id}")
//	public TechListing techListing(@PathVariable int id, @RequestBody TechListing techListing) {
//		//TODO: process PUT request
//		
//		return techListingService.updateTechListing(id, techListing);
//	}
	@PostMapping("")
	public ResponseEntity<?> add(
			@RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail, 
			@RequestParam(value =  "lang", required = false) String lang,	
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "createBy", required = false) String createBy,
			@RequestParam(value = "createDate", required = false) Date createDate,
			@RequestParam(value = "menu", required = false) String menu,
			@RequestParam(value = "TechCategory_ID", required = false) TechnologyCategory TechCategory_ID)
			throws IOException {
		try {
			byte[] fileBytes = thumbnail.getBytes();
			TechListing techListing = new TechListing();
			techListing.setLang(lang);
			techListing.setTechnologyName(name);
			techListing.setLink(link);
			techListing.setMetaDescription(description);
			techListing.setCreatedBy(createBy);
			techListing.setCreatedDate(createDate);
			techListing.setMenu(menu);
			techListing.setTechnologyCategory(TechCategory_ID);
			TechListing savedEntity = techListingService.addListing(techListing, fileBytes);
			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail,
			@RequestParam(value = "lang", required = false) String lang,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "createBy", required = false) String createBy,
			@RequestParam(value = "createDate", required = false) Date createDate,
			@RequestParam(value = "menu", required = false) String menu,
			@RequestParam(value = "TechCategory_ID", required = false) TechnologyCategory TechCategory_ID,
			@PathVariable int id) throws IOException {
		try {
			byte[] fileBytes = null;
			if (thumbnail != null) {
				fileBytes = thumbnail.getBytes();
			}
			TechListing techListing = new TechListing();
			techListing.setLang(lang);
			techListing.setTechnologyName(name);
			techListing.setLink(link);
			techListing.setMetaDescription(description);
			techListing.setCreatedBy(createBy);
			techListing.setCreatedDate(createDate);
			techListing.setMenu(menu);
			techListing.setTechnologyCategory(TechCategory_ID);
			TechListing updatedEntity = techListingService.updateTechListing(id, techListing, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteTechListing(@PathVariable int id) {
		techListingService.deleteTechnologyListing(id);
	}
}
