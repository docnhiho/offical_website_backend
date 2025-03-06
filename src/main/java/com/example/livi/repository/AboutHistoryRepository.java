package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.AboutHistory;

public interface AboutHistoryRepository extends JpaRepository<AboutHistory, Integer> {
	List<AboutHistory> findByLang(String lang);
}
