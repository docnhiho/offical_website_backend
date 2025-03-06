package com.example.livi.service;

import java.util.Base64;
import java.util.List;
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
	
	public List<MediaList> getMediaListsByLang(String lang) {
		return mediaListRepository.findByLang(lang);
	}

	public MediaList getMediaListById(int id) {
		return mediaListRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public MediaList addMediaList(MediaList mediaList, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		mediaList.setImage(base64Image);
		return mediaListRepository.save(mediaList);

	}

//	public MediaList updateMediaList(int id, MediaList mediaList) {
//		MediaList mediaList2 = getMediaListById(id);
//		if (mediaList.getTitle() != null) {
//			mediaList2.setTitle(mediaList.getTitle());
//		}
//		if (mediaList.getLink() != null) {
//			mediaList2.setLink(mediaList.getLink());
//		}
//		if (mediaList.getMediaType() != null) {
//			mediaList2.setMediaType(mediaList.getMediaType());
//		}
//		if (mediaList.getLang() != null) {
//			mediaList2.setLang(mediaList.getLang());
//		}
//
//		return mediaListRepository.save(mediaList2);
//	}
	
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
