package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceKeyFeatures;

public interface ServiceKeyFeaturesRepository extends JpaRepository<ServiceKeyFeatures, Integer> {
	List<ServiceKeyFeatures> findByServiceListing_IdAndServiceListing_Lang(int id, String lang);
}
