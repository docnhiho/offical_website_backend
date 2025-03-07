package com.example.livi.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.livi.model.HeroBanner;
import com.example.livi.model.ServiceListing;
import com.example.livi.model.TechListing;
import com.example.livi.service.HeroBannerService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/banner")
public class HeroBannerController {

	@Autowired
	private HeroBannerService heroBannerService;

	@GetMapping("")
	public List<HeroBanner> getAllBanners() {
		return heroBannerService.getAllBanner();
	}

	@GetMapping("/lang/{lang}")
	public List<HeroBanner> getAllBannersByLang(@PathVariable String lang) {
		return heroBannerService.getAllBannerByLang(lang);
	}

	@GetMapping("/search")
	public List<HeroBanner> getAllBannerByLangAndPageId(@RequestParam int pageId, @RequestParam String lang) {
		return heroBannerService.getAllBannerByLangAndPageId(pageId, lang);
	}
	
	@GetMapping("/searchservice")
	public List<HeroBanner> getAllBannerByLangAndServiceId(@RequestParam int serviceId, @RequestParam String lang) {
		return heroBannerService.getAllBannerByServiceIdAndLang(serviceId, lang);
	}
	
	@GetMapping("/searchtech")
	public List<HeroBanner> getAllBannerByLangAndTechId(@RequestParam int techId, @RequestParam String lang) {
		return heroBannerService.getAllBannerByTechIdAndLang(techId, lang);
	}

	@GetMapping("/{id}")
	public HeroBanner getBannerById(@PathVariable int id) {
		return heroBannerService.getBannerById(id);
	}

	@PostMapping("/{sessionId}")
	public ResponseEntity<?> add(@RequestParam("image") MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadline", required = false) String subheadline,
			@RequestParam(value = "buttonText", required = false) String buttonText,
			@RequestParam(value = "Link", required = false) String link,
			@RequestParam(value = "Lang", required = false) String lang,
			@RequestParam(value = "ServiceListing_ID", required = false) ServiceListing ServiceListing_ID,
			@RequestParam(value = "Technology_ID", required = false) TechListing Technology_ID,
			@PathVariable int sessionId) throws IOException {
		try {
			byte[] fileBytes = image.getBytes();
			HeroBanner heroBanner = new HeroBanner();
			heroBanner.setHeadLine(headline);
			heroBanner.setSubHeadline(subheadline);
			heroBanner.setButtonText(buttonText);
			heroBanner.setLink(link);
			heroBanner.setLang(lang);
			heroBanner.setServiceListing(ServiceListing_ID);
			heroBanner.setTechListing(Technology_ID);
			HeroBanner savedEntity = heroBannerService.addSBanner(heroBanner, sessionId, fileBytes);

			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@RequestParam(value = "image", required = false) MultipartFile image,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "subheadlne", required = false) String subheadlne,
			@RequestParam(value = "buttonText", required = false) String buttonText,
			@RequestParam(value = "Link", required = false) String link,
			@RequestParam(value = "Lang", required = false) String lang,
			@RequestParam(value = "ServiceListing_ID", required = false) ServiceListing ServiceListing_ID,
			@RequestParam(value = "Technology_ID", required = false) TechListing Technology_ID, @PathVariable int id)
			throws IOException {
		try {
			byte[] fileBytes = null;
			if (image != null) {
				fileBytes = image.getBytes();
			}
			HeroBanner heroBanner = new HeroBanner();
			heroBanner.setSubHeadline(subheadlne);
			heroBanner.setHeadLine(headline);
			heroBanner.setLink(link);
			heroBanner.setButtonText(buttonText);
			heroBanner.setLang(lang);
			heroBanner.setServiceListing(ServiceListing_ID);
			heroBanner.setTechListing(Technology_ID);

			HeroBanner updatedEntity = heroBannerService.updateBanner(id, heroBanner, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public void deleteBanner(@PathVariable int id) {
		heroBannerService.deleteBanner(id);
	}
}
