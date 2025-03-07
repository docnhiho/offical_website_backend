package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceInfo;


public interface ServiceRepository extends JpaRepository<ServiceInfo, Integer> {
	List<ServiceInfo> findByServiceListing_Id(int id);
}
