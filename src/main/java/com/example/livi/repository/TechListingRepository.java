package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.livi.model.TechListing;

@Repository
public interface TechListingRepository extends JpaRepository<TechListing, Integer> {
	List<TechListing> findByTechnologyCategory_Id(int id);
	List<TechListing> findByLang(String lang);

    @Query("SELECT technologyName, metaDescription, lang, id, link , technologyCategory.id FROM TechListing where lang = :lang")
    List<Object[]> findAllTechListingFilter(@Param("lang") String lang);
    
    @Query("SELECT techNote from TechListing where id = :id")
    String findTechListingFilter(@Param("id") int id);
}
