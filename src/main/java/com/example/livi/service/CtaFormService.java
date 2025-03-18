package com.example.livi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.CtaForm;
import com.example.livi.repository.CtaFormRepository;

@Service
public class CtaFormService {
	@Autowired
	private CtaFormRepository ctaFormRepository;

	public List<CtaForm> getCtaForms() {
		return ctaFormRepository.findAll();
	}
	
	public CtaForm getCtaFormById(int id) {
		return ctaFormRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}
	
	public CtaForm addCtaForm(CtaForm ctaForm) {
		return ctaFormRepository.save(ctaForm);
	}
	
	public CtaForm updateCtaForm(int id, CtaForm ctaForm) {
		CtaForm ctaForm2 = getCtaFormById(id);
		if(ctaForm.getName() != null) {
			ctaForm2.setName(ctaForm.getName());
		}
		if(ctaForm.getEmail() != null) {
			ctaForm2.setEmail(ctaForm.getEmail());
		}
		if(ctaForm.getPhone() != null) {
			ctaForm2.setPhone(ctaForm.getPhone());
		}
		if(ctaForm.getCountry() != null) {
			ctaForm2.setCountry(ctaForm.getCountry());
		}
		if(ctaForm.getService() != null) {
			ctaForm2.setService(ctaForm.getService());
		}
		if(ctaForm.getMessage() != null) {
			ctaForm2.setMessage(ctaForm.getMessage());
		}
		if(ctaForm.getLang() != null) {
			ctaForm2.setLang(ctaForm.getLang());
		}
		return ctaFormRepository.save(ctaForm2);
	}
	
	public void deleteCtaForm(int id) {
		if(!ctaFormRepository.existsById(id)) {
	        throw new RuntimeException("HomelistClient not found with id: " + id);
		}
		ctaFormRepository.deleteById(id);
	}
	
}
