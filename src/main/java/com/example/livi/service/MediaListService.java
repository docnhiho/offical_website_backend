package com.example.livi.service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.MediaList;
import com.example.livi.repository.MediaListRepository;

@Service
public class MediaListService {

	@Autowired
	private MediaListRepository mediaListRepository;


	public List<MediaList> getMediaLists() {
		return mediaListRepository.findAll();
	}
	
	public String getMediaNote(int id) {
		return mediaListRepository.findMediaFilter(id);
	}
	
	public List<MediaList> getMediaListsByLang(String lang) {
		return mediaListRepository.findByLang(lang);
	}

	public List<Map<String, Object>> searchMedia(String title, Integer typeId, String lang) {
	    List<Object[]> results = mediaListRepository.searchMedia(title, typeId, lang);

	    List<Map<String, Object>> mediaList = new ArrayList<>();
	    for (Object[] row : results) {
	        Map<String, Object> media = new HashMap<>();
	        media.put("id", row[0]);
	        media.put("mediaType.id", row[1]);
	        media.put("title", row[2]);
	        media.put("link", row[3]);
	        media.put("image", row[4]);
	        media.put("date", row[5]);
	        media.put("description", row[6]);
	        media.put("lang", row[7]);
	        media.put("mediaType.name", row[8]);
	        media.put("mediaType.type", row[9]);
	        mediaList.add(media);
	    }
	    return mediaList;
	}
	
	public MediaList getMediaListById(int id) {
		return mediaListRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public MediaList addMediaList(MediaList mediaList, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		mediaList.setImage(base64Image);
		return mediaListRepository.save(mediaList);

	}

	
	public MediaList updateMediaList(int id, MediaList mediaList, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<MediaList> optional = mediaListRepository.findById(id);
		if (optional.isPresent()) {
			MediaList existingEntity = optional.get();
			if (mediaList.getLang() != null) {
				existingEntity.setLang(mediaList.getLang());
			}
			if (mediaList.getTitle() != null) {
				existingEntity.setTitle(mediaList.getTitle());
			}
			if (mediaList.getLink() != null) {
				existingEntity.setLink(mediaList.getLink());
			}
			if (mediaList.getMediaType() != null) {
				existingEntity.setMediaType(mediaList.getMediaType());
			}
			if (mediaList.getDate() != null) {
				existingEntity.setDate(mediaList.getDate());
			}
			if (mediaList.getHeadline() != null) {
				existingEntity.setHeadline(mediaList.getHeadline());
			}			
			if (mediaList.getDescription() != null) {
				existingEntity.setDescription(mediaList.getDescription());
			}
			if (mediaList.getHotSearch() != null) {
				existingEntity.setHotSearch(mediaList.getHotSearch());
			}
			if (mediaList.getSuggBlog() != null) {
				existingEntity.setSuggBlog(mediaList.getSuggBlog());
			}
			if (mediaList.getSuggVideo() != null) {
				existingEntity.setSuggVideo(mediaList.getSuggVideo());
			}
			
		    if (mediaList.getDropDownMenu() != null && mediaList.getDropDownMenu().trim().isEmpty()) {
		    	existingEntity.setDropDownMenu(null);
		    } else {
		    	existingEntity.setDropDownMenu(mediaList.getDropDownMenu());
		    }
		    
			if (base64Image != null && !base64Image.equals(existingEntity.getImage())) {
				existingEntity.setImage(base64Image);
			}
			return mediaListRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("AboutAwardRecognition not found with ID " + id);
		}
	}

	public void deleteMediaList(int id) {
		if (!mediaListRepository.existsById(id)) {
			throw new RuntimeException("Banner not found with id: " + id);
		}
		mediaListRepository.deleteById(id);
	}
}
