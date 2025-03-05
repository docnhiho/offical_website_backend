package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.livi.model.TechListing;

@Repository
public interface TechListingRepository extends JpaRepository<TechListing, Integer> {
	List<TechListing> findByTechnologyCategory_Id(int id);
	List<TechListing> findByLang(String lang);

}
