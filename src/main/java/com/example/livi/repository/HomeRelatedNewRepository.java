package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.HomeRelatedNew;

public interface HomeRelatedNewRepository extends JpaRepository<HomeRelatedNew, Integer> {
	List<HomeRelatedNew> findByMediaList_Lang(String lang);
}
