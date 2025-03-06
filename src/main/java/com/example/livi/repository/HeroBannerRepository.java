package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.livi.model.HeroBanner;


@Repository
public interface HeroBannerRepository extends JpaRepository<HeroBanner, Integer>{
	List<HeroBanner> findByLang(String lang);
	List<HeroBanner> findBySession_Page_IdAndLang(int pageId, String lang);
}
