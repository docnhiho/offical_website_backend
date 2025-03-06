package com.example.livi.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.HomeAboutUs;

public interface HomeAboutUsRepository extends JpaRepository<HomeAboutUs, Integer> {
	List<HomeAboutUs> findByLang(String lang);
}
