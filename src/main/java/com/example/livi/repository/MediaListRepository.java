package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.MediaList;

public interface MediaListRepository extends JpaRepository<MediaList, Integer> {
	List<MediaList> findByLang(String lang);
}
