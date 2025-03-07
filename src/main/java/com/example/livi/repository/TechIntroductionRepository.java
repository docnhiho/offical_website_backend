package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.TechIntroduction;

public interface TechIntroductionRepository extends JpaRepository<TechIntroduction, Integer> {
	List<TechIntroduction> findByTechListing_Id(int id);
	List<TechIntroduction> findByTechListing_IdAndTechListing_Lang(int id, String lang);

}
