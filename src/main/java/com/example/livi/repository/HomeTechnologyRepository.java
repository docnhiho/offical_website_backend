package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.HomeTechnology;

public interface HomeTechnologyRepository extends JpaRepository<HomeTechnology, Integer>{
	List<HomeTechnology> findByTechListing_Lang(String lang);
}
