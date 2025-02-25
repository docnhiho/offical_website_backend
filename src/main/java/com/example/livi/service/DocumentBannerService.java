package com.example.livi.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.livi.model.DocumentBanner;
import com.example.livi.model.Section;
import com.example.livi.repository.DocumentBannerRepository;
import com.example.livi.repository.SectionRepository;
import com.example.livi.model.ServiceListing;

@Service
public class DocumentBannerService {
	@Value("${file.upload-dir}")
	private String uploadDir;
	
	@Autowired
	private DocumentBannerRepository documentBannerRepository;
	@Autowired
	private SectionRepository sessionRepository;
	
	public List<DocumentBanner> getDocumentBanners(){
		return documentBannerRepository.findAll();
	}
	
	public DocumentBanner getDocumentBannerById(int id) {
		return documentBannerRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}
	
    public DocumentBanner uploadFile(MultipartFile file, int sessionId, String language, ServiceListing ServiceListing_ID) throws IOException {
        Section session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not available: " + sessionId));
       
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName);
        Files.createDirectories(filePath.getParent());
        Files.write(filePath, file.getBytes());

        DocumentBanner banner = new DocumentBanner();
        banner.setSession(session);
        banner.setLanguage(language);
        banner.setServiceListing(ServiceListing_ID);
        banner.setPath(filePath.toString());
        banner.setAttachement(file.getOriginalFilename());

        return documentBannerRepository.save(banner);
    }

    
    public byte[] downloadFile(int id) throws IOException {
        DocumentBanner banner = documentBannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not available: " + id));
        Path filePath = Paths.get(banner.getPath());
        return Files.readAllBytes(filePath);
    }

    
}
