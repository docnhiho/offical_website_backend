package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.SerivceRelatedNew;

public interface SerivceRelatedNewRepository extends JpaRepository<SerivceRelatedNew, Integer> {
	List<SerivceRelatedNew> findByServiceListing_IdAndServiceListing_Lang(int id, String Lang);
}
