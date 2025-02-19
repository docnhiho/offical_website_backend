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

import com.example.livi.model.ClientBrandList;
import com.example.livi.model.ClientBrandType;
import com.example.livi.service.ClientBrandListService;

@RestController
@RequestMapping("/clientbrandlist")
public class ClientBrandListController {

	@Autowired
	private ClientBrandListService clientBrandListService;
	
	@GetMapping("")
	public List<ClientBrandList> getAllSessions() {
		return clientBrandListService.getBrandLists();
	}
	
	@GetMapping("{id}")
	public ClientBrandList getSessionById(@PathVariable int id) {
		return clientBrandListService.getBrandListById(id);
	}
	
//	@PostMapping("")
//	public ClientBrandList addSession(@RequestBody ClientBrandList clientBrandList) {
//		//TODO: process POST request
//		return clientBrandListService.addClientBrandList(clientBrandList);
//	}
//	
//	@PutMapping("/{id}")
//	public ClientBrandList updateSession(@PathVariable int id, @RequestBody ClientBrandList clientBrandList) {
//		return clientBrandListService.updateBrandList(id, clientBrandList);
//	}
	
	@PostMapping("")
	public ResponseEntity<?> add(
			@RequestParam(value =  "image", required = false) MultipartFile image, 
			@RequestParam(value = "lang", required = false) String lang,	
			@RequestParam(value = "name", required = false) String name,	
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "note", required = false) String note,	
			@RequestParam(value =  "ClientBrandType_ID", required = false) ClientBrandType ClientBrandType_ID)
			throws IOException {
		try {
			byte[] fileBytes = image.getBytes();
			ClientBrandList clientBrandList = new ClientBrandList();
			clientBrandList.setClientBrandType(ClientBrandType_ID);
			clientBrandList.setName(name);
			clientBrandList.setLang(lang);
			clientBrandList.setLink(link);
			clientBrandList.setNote(note);
			ClientBrandList savedEntity = clientBrandListService.addClientBrandList(clientBrandList, fileBytes);

			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(
			@RequestParam(value =  "image", required = false) MultipartFile image, 
			@RequestParam(value = "lang", required = false) String lang,	
			@RequestParam(value = "name", required = false) String name,	
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "note", required = false) String note,	
			@RequestParam(value =  "ClientBrandType_ID", required = false) ClientBrandType ClientBrandType_ID,
			@PathVariable int id) throws IOException {
		try {
			byte[] fileBytes = null;
			if (image != null) {
				fileBytes = image.getBytes();
			}
			ClientBrandList clientBrandList = new ClientBrandList();
			clientBrandList.setClientBrandType(ClientBrandType_ID);
			clientBrandList.setName(name);
			clientBrandList.setLang(lang);
			clientBrandList.setLink(link);
			clientBrandList.setNote(note);;
			ClientBrandList updatedEntity = clientBrandListService.updateBrandList(id, clientBrandList, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{id}")
	public void deleteClientBrandList(@PathVariable int id) {
		clientBrandListService.deleteClientBrandList(id);
	}
}
