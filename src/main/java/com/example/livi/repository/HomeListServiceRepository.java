package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.HomeListService;

public interface HomeListServiceRepository extends JpaRepository<HomeListService, Integer>{
	List<HomeListService> findByServiceListing_Lang(String lang);
}
