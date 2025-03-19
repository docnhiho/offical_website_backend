package com.example.livi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpServletRequest;

import com.example.livi.model.DocumentBanner;
import com.example.livi.model.ServiceListing;
import com.example.livi.service.DocumentBannerService;

@RestController
@RequestMapping("/documentbanner")
public class DocumentBannerController {

	@Autowired
	private DocumentBannerService documentBannerService;
	
	@Autowired
	
	@GetMapping("")
	public List<DocumentBanner> getDocumentBanners() {
		return documentBannerService.getDocumentBanners();
	}
	
	@GetMapping("/{id}")
	public DocumentBanner getDocumentBannerById(@PathVariable int id) {
		return documentBannerService.getDocumentBannerById(id);
	}
	
    @PostMapping("/{sessionId}")
    public ResponseEntity<DocumentBanner> uploadFile(
            @PathVariable("sessionId") int sessionId,  
            @RequestParam("file") MultipartFile file,
            @RequestParam("language") String language,
            @RequestParam("ServiceListing_ID") ServiceListing ServiceListing_ID
    ) {
        try {
            DocumentBanner savedBanner = documentBannerService.uploadFile(file, sessionId, language, ServiceListing_ID);
            return ResponseEntity.ok(savedBanner);
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/download/{id}")
    public ResponseEntity<String> getDownloadUrl(@PathVariable int id, HttpServletRequest request) {
        try {
            DocumentBanner banner = documentBannerService.getDocumentBannerById(id);

            // Lấy domain của server động
            String serverDomain = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();

            // URL đầy đủ của file
            String fileUrl = serverDomain + "/documentbanner/file/" + id;

            return ResponseEntity.ok(fileUrl);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("File not found");
        }
    }

    @GetMapping("/file/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable int id) {
        try {
            DocumentBanner banner = documentBannerService.getDocumentBannerById(id);
            byte[] fileData = documentBannerService.downloadFile(id);

            String originalFileName = banner.getAttachement();
            String fileExtension = getFileExtension(originalFileName);
            MediaType mediaType = getMediaTypeForFile(fileExtension);

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + originalFileName + "\"")
                    .body(fileData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    private String getFileExtension(String fileName) {
        int lastIndex = fileName.lastIndexOf(".");
        return (lastIndex == -1) ? "" : fileName.substring(lastIndex + 1);
    }

    private MediaType getMediaTypeForFile(String extension) {
        switch (extension.toLowerCase()) {
            case "jpg":
            case "jpeg":
                return MediaType.IMAGE_JPEG;
            case "png":
                return MediaType.IMAGE_PNG;
            case "webp":
                return MediaType.parseMediaType("image/webp");
            case "pdf":
                return MediaType.APPLICATION_PDF;
            default:
                return MediaType.APPLICATION_OCTET_STREAM;
        }
    }
 

}
