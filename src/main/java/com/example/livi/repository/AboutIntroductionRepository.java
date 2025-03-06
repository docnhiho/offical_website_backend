package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.AboutIntroduction;

public interface AboutIntroductionRepository extends JpaRepository<AboutIntroduction, Integer> {
	List<AboutIntroduction> findByLang(String lang);
}
