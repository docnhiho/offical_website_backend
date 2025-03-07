package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceIntroduction;

public interface ServiceIntrodictionRepository extends JpaRepository<ServiceIntroduction, Integer> {
	List<ServiceIntroduction> findByServiceListing_IdAndServiceListing_Lang(int id, String lang);
}
