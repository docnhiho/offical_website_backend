package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.AboutLiviLife;

public interface AboutLiviLifeRepository extends JpaRepository<AboutLiviLife, Integer> {
	List<AboutLiviLife> findByLang(String lang);
}
