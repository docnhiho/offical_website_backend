package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.TechnologyCategory;

public interface TechnologyCategoryRepository extends JpaRepository<TechnologyCategory, Integer>{
	List<TechnologyCategory> findByLang(String lang);
}
