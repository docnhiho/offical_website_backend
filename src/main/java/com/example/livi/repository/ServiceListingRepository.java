package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.livi.model.ServiceListing;

@Repository
public interface ServiceListingRepository extends JpaRepository<ServiceListing, Integer> {
	List<ServiceListing> findByServiceCategory_Id(int id);
	List<ServiceListing> findByLang(String lang);
	
    @Query("SELECT name, description,lang, id, link, serviceCategory.id FROM ServiceListing where lang = :lang")
    List<Object[]> findAllServiceListingFilter(@Param("lang") String lang);
    
    @Query("SELECT serviceNote FROM ServiceListing where id = :id")
    String findServiceListingFilter(@Param("id") int id);
}
