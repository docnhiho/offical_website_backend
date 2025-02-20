package com.example.livi.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.livi.model.ClientBrandList;
import com.example.livi.model.DocumentBanner;
import com.example.livi.model.Section;
import com.example.livi.repository.DocumentBannerRepository;
import com.example.livi.repository.SectionRepository;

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
	
    public DocumentBanner uploadFile(MultipartFile file, int sessionId, String language) throws IOException {
        Section session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session không tồn tại với id: " + sessionId));
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName);
        Files.createDirectories(filePath.getParent());
        Files.write(filePath, file.getBytes());

        DocumentBanner banner = new DocumentBanner();
        banner.setSession(session);
        banner.setLanguage(language);
        banner.setPath(filePath.toString());
        banner.setAttachement(file.getOriginalFilename());

        return documentBannerRepository.save(banner);
    }
    
//	public DocumentBanner uploadFile(int id, DocumentBanner documentBanner, byte[] fileBytes) {
//		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
//				: null;
//		Optional<DocumentBanner> optional = clientBrandListRepository.findById(id);
//		if (optional.isPresent()) {
//			ClientBrandList existingEntity = optional.get();
//			if (clientBrandList.getLang() != null) {
//				existingEntity.setLang(clientBrandList.getLang());
//			}
//			if (clientBrandList.getClientBrandType() != null) {
//				existingEntity.setClientBrandType(null);
//			}
//			if (clientBrandList.getName() != null) {
//				existingEntity.setName(clientBrandList.getName());
//			}
//			if (clientBrandList.getLink() != null) {
//				existingEntity.setLink(clientBrandList.getLink());
//			}
//			if (clientBrandList.getNote() != null) {
//				existingEntity.setNote(clientBrandList.getNote());
//			}
//			if (base64Image != null && !base64Image.equals(existingEntity.getImage())) {
//				existingEntity.setImage(base64Image);
//			}
//			return clientBrandListRepository.save(existingEntity);
//		} else {
//			throw new IllegalArgumentException("AboutAwardRecognition not found with ID " + id);
//		}
//	}
    
    public byte[] downloadFile(int id) throws IOException {
        DocumentBanner banner = documentBannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File không tồn tại với id: " + id));
        Path filePath = Paths.get(banner.getPath());
        return Files.readAllBytes(filePath);
    }

    
}
