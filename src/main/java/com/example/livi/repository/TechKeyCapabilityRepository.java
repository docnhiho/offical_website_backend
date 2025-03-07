package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.TechKeyCapability;

public interface TechKeyCapabilityRepository extends JpaRepository<TechKeyCapability, Integer> {
	List<TechKeyCapability> findByTechListing_Id(int id);
	List<TechKeyCapability> findByTechListing_IdAndTechListing_Lang(int id, String lang);

}
