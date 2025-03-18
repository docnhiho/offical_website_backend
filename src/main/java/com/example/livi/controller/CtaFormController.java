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

import com.example.livi.model.CtaForm;
import com.example.livi.service.CtaFormService;

@RestController
@RequestMapping("/ctaform")
public class CtaFormController {

	@Autowired
	private CtaFormService ctaFormService;
	
	@GetMapping("")
	public List<CtaForm> getCtaForm() {
		return ctaFormService.getCtaForms();
	}
	
	@GetMapping("{id}")
	public CtaForm getCtaFormById(@PathVariable int id) {
		return ctaFormService.getCtaFormById(id);
	}
	
	@PostMapping("")
	public CtaForm addCtaForm(@RequestBody CtaForm ctaForm) {
		//TODO: process POST request
		return ctaFormService.addCtaForm(ctaForm);
	}
	
	@PutMapping("/{id}")
	public CtaForm updateCtaForm(@PathVariable int id, @RequestBody CtaForm ctaForm) {
		return ctaFormService.updateCtaForm(id, ctaForm);
	}
	
	@DeleteMapping("/{id}")
	public void deleteHomelistClient(@PathVariable int id) {
		ctaFormService.deleteCtaForm(id);
	}
}
