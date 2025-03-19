package com.example.livi.controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.livi.model.MediaList;
import com.example.livi.model.MediaType;
import com.example.livi.service.MediaListService;

@RestController
@RequestMapping("/medialist")
public class MediaListController {

	@Autowired
	private MediaListService mediaListService;

	@GetMapping("")
	public List<MediaList> getAllSessions() {
		return mediaListService.getMediaLists();
	}

	@GetMapping("/lang/{lang}")
	public List<MediaList> getAllSessionsByLang(@PathVariable String lang) {
		return mediaListService.getMediaListsByLang(lang);
	}

	@GetMapping("/search")
	public List<Map<String, Object>> searchMedia(
	        @RequestParam(required = false) String title,
	        @RequestParam(required = false) Optional<Integer> typeId,
	        @RequestParam(required = false) String lang) {
	    return mediaListService.searchMedia(title, typeId.orElse(null), lang);
	}

	
	@GetMapping("{id}")
	public MediaList getSessionById(@PathVariable int id) {
		return mediaListService.getMediaListById(id);
	}
	
	@GetMapping("/note/{id}")
	public String getMediaNote(@PathVariable int id) {
		return mediaListService.getMediaNote(id);
	}

	@PostMapping("")
	public ResponseEntity<?> add(@RequestParam(value = "image", required = false) MultipartFile image,
			@RequestParam(value = "lang", required = false) String lang,
			@RequestParam(value = "title", required = false) String title,
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "date", required = false) Date date,
			@RequestParam(value = "suggBlog", required = false) Boolean suggBlog,
			@RequestParam(value = "hotSearch", required = false) Boolean hotSearch,
			@RequestParam(value = "suggVideo", required = false) Boolean suggVideo,
			@RequestParam(value = "dropDownMenu", required = false) String dropDownMenu,
			@RequestParam(value = "MediaType_Id", required = false) MediaType MediaType_Id) throws IOException {
		try {
			byte[] fileBytes = image.getBytes();
			MediaList mediaList = new MediaList();
			mediaList.setTitle(title);
			mediaList.setLang(lang);
			mediaList.setLink(link);
			mediaList.setDescription(description);
			mediaList.setHeadline(headline);
			mediaList.setMediaType(MediaType_Id);
			mediaList.setDate(date);
			mediaList.setSuggBlog(suggBlog);
			mediaList.setHotSearch(hotSearch);
			mediaList.setSuggVideo(suggVideo);
			mediaList.setDropDownMenu(dropDownMenu);
			MediaList savedEntity = mediaListService.addMediaList(mediaList, fileBytes);

			return ResponseEntity.ok(savedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@RequestParam(value = "image", required = false) MultipartFile image,
			@RequestParam(value = "lang", required = false) String lang,
			@RequestParam(value = "title", required = false) String title,
			@RequestParam(value = "link", required = false) String link,
			@RequestParam(value = "headline", required = false) String headline,
			@RequestParam(value = "description", required = false) String description,
			@RequestParam(value = "date", required = false) Date date,
			@RequestParam(value = "suggBlog", required = false) Boolean suggBlog,
			@RequestParam(value = "hotSearch", required = false) Boolean hotSearch,
			@RequestParam(value = "suggVideo", required = false) Boolean suggVideo,
			@RequestParam(value = "dropDownMenu", required = false) String dropDownMenu,
			@RequestParam(value = "MediaType_Id", required = false) MediaType MediaType_Id, @PathVariable int id)
			throws IOException {
		try {
			byte[] fileBytes = null;
			if (image != null) {
				fileBytes = image.getBytes();
			}
//			if ("###NULL###".equals(dropDownMenu) || dropDownMenu.trim().isEmpty()) {
//				dropDownMenu = null;
//			}
			MediaList mediaList = new MediaList();
			mediaList.setTitle(title);
			mediaList.setLang(lang);
			mediaList.setLink(link);
			mediaList.setDescription(description);
			mediaList.setHeadline(headline);
			mediaList.setMediaType(MediaType_Id);
			mediaList.setDate(date);
			mediaList.setSuggBlog(suggBlog);
			mediaList.setHotSearch(hotSearch);
			mediaList.setSuggVideo(suggVideo);
			mediaList.setDropDownMenu(dropDownMenu);

			MediaList updatedEntity = mediaListService.updateMediaList(id, mediaList, fileBytes);

			return ResponseEntity.ok(updatedEntity);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public void deleteMediaList(@PathVariable int id) {
		mediaListService.deleteMediaList(id);
	}
}