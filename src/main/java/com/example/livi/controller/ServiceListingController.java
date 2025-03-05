package com.example.livi.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.livi.model.CTABanner;
import com.example.livi.model.ServiceCategory;
import com.example.livi.model.ServiceListing;
import com.example.livi.service.ServiceListingService;

@RestController
@RequestMapping("/servicelisting")
public class ServiceListingController {

	@Autowired
	private ServiceListingService serviceListingService;
	
	@GetMapping("")
	public List<ServiceListing> getServiceListing(){
		return serviceListingService.getServiceListing();
	}
	
	@GetMapping("/{id}")
	public ServiceListing getServiceListingById(@PathVariable int id) {
		return serviceListingService.getServiceListingById(id);
	}
	
	@GetMapping("/category/{categoryId}")
	public List<ServiceListing> getServiceByCategory(@PathVariable int categoryId){
		return serviceListingService.getServiceByCategory(categoryId);
	}
	
	@GetMapping("/lang/{lang}")
	public List<ServiceListing> getServiceByLang(@PathVariable String lang){
		return serviceListingService.getServiceByLang(lang);
	}
	
//	@PostMapping("/{sessionId}")
//	public ServiceListing addServiceListing(@RequestBody ServiceListing serviceListing, @PathVariable int sessionId) {
//		//TODO: process POST request
//		
//		return serviceListingService.addServiceListing(serviceListing, sessionId);
//	}
	
//	@PutMapping("/{id}")
//	public ServiceListing updateServiceListing(@PathVariable int id, @RequestBody ServiceListing serviceListing) {
//		//TODO: process PUT request
//		
//		return serviceListingService.updatetServiceListing(id, serviceListing);
//	}
	
	@PostMapping("")
	public ResponseEntity<?> add(@RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail, 
			@RequestParam(value  =  "lang", required = false) String lang,	
			@RequestParam("name") String name,	
			@RequestParam("link") String link,	
			@RequestParam("description") String description,	
			@RequestParam("createBy") String createBy,	
			@RequestParam("createDate") Date createDate,
			@RequestParam(value =  "menu", required = false) String menu,	
			@RequestParam("ServiceCategory_ID") ServiceCategory ServiceCategory_ID)
			throws IOException {
		try {
			byte[] fileBytes = thumbnail.getBytes();
			ServiceListing serviceListing = new ServiceListing();
			serviceListing.setLang(lang);
			serviceListing.setName(name);
			serviceListing.setLink(link);
			serviceListing.setDescription(description);
			serviceListing.setCreateBy(createBy);
			serviceListing.setCreateDate(createDate);
			serviceListing.setMenu(menu);
			serviceListing.setServiceCategory(ServiceCategory_ID);
			ServiceListing savedEntity = serviceListingService.addServiceListing(serviceListing, fileBytes);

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
			@RequestParam(value = "ServiceCategory_ID", required = false) ServiceCategory ServiceCategory_ID,
			@PathVariable int id) throws IOException {
		try {
			byte[] fileBytes = null;
			if (thumbnail != null) {
				fileBytes = thumbnail.getBytes();
			}
			ServiceListing serviceListing = new ServiceListing();
			serviceListing.setLang(lang);
			serviceListing.setName(name);
			serviceListing.setLink(link);
			serviceListing.setDescription(description);
			serviceListing.setCreateBy(createBy);
			serviceListing.setCreateDate(createDate);
			serviceListing.setMenu(menu);
			serviceListing.setServiceCategory(ServiceCategory_ID);
			ServiceListing updatedEntity = serviceListingService.updatetServiceListing(id, serviceListing, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteServiceListing(@PathVariable int id) {
		serviceListingService.deleteServiceListing(id);
	}
}
