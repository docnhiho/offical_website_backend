package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceBrand;

public interface ServiceBrandRepository extends JpaRepository<ServiceBrand, Integer> {
	List<ServiceBrand> findByServiceListing_Id(int id);
}
