package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.livi.model.HeroBanner;


@Repository
public interface HeroBannerRepository extends JpaRepository<HeroBanner, Integer>{
	List<HeroBanner> findByLang(String lang);
	List<HeroBanner> findBySession_Page_IdAndLang(int pageId, String lang);
	List<HeroBanner> findByServiceListing_IdAndServiceListing_Lang(int serviceId, String lang) ;
	List<HeroBanner> findByTechListing_IdAndTechListing_Lang(int techId, String lang) ;
	
	@Query("SELECT h FROM HeroBanner h WHERE h.serviceListing IS NOT NULL AND h.serviceListing.id = :serviceId AND h.serviceListing.lang = :lang")
	List<HeroBanner> findHeroBannersByServiceListingAndLang(@Param("serviceId") int serviceId, @Param("lang") String lang);
	
}
