package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceListing;

public interface ServiceListingRepository extends JpaRepository<ServiceListing, Integer> {
	List<ServiceListing> findByServiceCategory_Id(int id);
	List<ServiceListing> findByLang(String lang);

}
