package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.TechInfo;

public interface TechInfoRepository extends JpaRepository<TechInfo, Integer>{
	List<TechInfo> findByTechListing_Id(int id);
	List<TechInfo> findByTechListing_IdAndTechListing_Lang(int id, String lang);
}
