package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.AboutAwardRecognition;

public interface AboutAwardRecognitionRepository extends JpaRepository<AboutAwardRecognition, Integer> {
	List<AboutAwardRecognition> findByLang(String lang);
}
