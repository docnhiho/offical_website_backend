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


import com.example.livi.model.ServiceInfo;
import com.example.livi.model.ServiceListing;

import com.example.livi.service.ServiceInfoService;

@RestController
@RequestMapping("/serviceinfo")
public class ServiceInfoController {
	@Autowired
	private ServiceInfoService serviceInfoService;
	
	@GetMapping("")
	public List<ServiceInfo> getallInfos() {
		return serviceInfoService.getAllInfos();
	}
	
	@GetMapping("search/{id}")
	public List<ServiceInfo> getallInfosById(@PathVariable int id) {
		return serviceInfoService.getAllInfosByServiceId(id);
	}
	
	@GetMapping("search")
	public List<ServiceInfo> getallInfosByIdAndLang(@RequestParam int id, @RequestParam String lang) {
		return serviceInfoService.getAllInfosByServiceIdAndLang(id, lang);
	}
	@GetMapping("/{id}")
	public ServiceInfo getInfobyId(@PathVariable int id) {
		return serviceInfoService.getInfoById(id);
	}
	
	@PostMapping("")
	public ResponseEntity<?> add(
			@RequestParam(value =  "image", required = false) MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadlne", required = false) String subheadlne,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam("ServiceListing_ID") ServiceListing ServiceListing_ID
			) throws IOException {
		try {
			byte[] fileBytes = image.getBytes();
			ServiceInfo serviceInfo = new ServiceInfo();
			serviceInfo.setHeadline(headline);
			serviceInfo.setDescription(description);
			serviceInfo.setSubheadline(subheadlne);
			serviceInfo.setName(name);
			serviceInfo.setServiceListing(ServiceListing_ID);
			ServiceInfo savedEntity = serviceInfoService.addInfo(serviceInfo,fileBytes);

			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> update(
			@RequestParam(value =  "image", required = false) MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadlne", required = false) String subheadlne,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam("ServiceListing_ID") ServiceListing ServiceListing_ID,
			@PathVariable int id) throws IOException {
		try {
			byte[] fileBytes = null;
			if (image != null) {
				fileBytes = image.getBytes();
			}
			ServiceInfo serviceInfo = new ServiceInfo();
			serviceInfo.setHeadline(headline);
			serviceInfo.setDescription(description);
			serviceInfo.setSubheadline(subheadlne);
			serviceInfo.setName(name);
			serviceInfo.setServiceListing(ServiceListing_ID);
			ServiceInfo updatedEntity = serviceInfoService.updateInfo(id, serviceInfo, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteInfo(@PathVariable int id) {
		serviceInfoService.deleteInfo(id);
	}
}
