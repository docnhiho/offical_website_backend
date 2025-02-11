package com.example.livi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.ServiceInfo;


public interface ServiceRepository extends JpaRepository<ServiceInfo, Integer> {

}
