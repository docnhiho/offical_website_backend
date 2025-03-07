package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.TechRelateNew;

public interface TechRelateNewRepository extends JpaRepository<TechRelateNew, Integer>{
	List<TechRelateNew> findByTechListing_IdAndTechListing_Lang(int id, String lang);
}
