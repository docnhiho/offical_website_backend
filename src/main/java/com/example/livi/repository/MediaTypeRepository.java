package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.MediaType;

public interface MediaTypeRepository extends JpaRepository<MediaType, Integer> {
	List<MediaType> findByLang(String lang);
}
