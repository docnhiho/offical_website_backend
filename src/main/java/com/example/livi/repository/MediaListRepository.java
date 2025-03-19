package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.livi.model.MediaList;

public interface MediaListRepository extends JpaRepository<MediaList, Integer> {
	List<MediaList> findByLang(String lang);
	
	
    @Query("SELECT id, mediaType.id, title, link, image, date, description, lang, mediaType.name, mediaType.type FROM MediaList m WHERE " +
            "(:title IS NULL OR m.title LIKE CONCAT('%', :title, '%')) " +
            "AND (:typeId IS NULL OR m.mediaType.id = :typeId OR m.mediaType IS NULL) " +
            "AND (:lang IS NULL OR m.lang = :lang)")
    List<Object[]> searchMedia(
            @Param("title") String title,
            @Param("typeId") Integer typeId,
            @Param("lang") String lang
    );
    
    @Query("SELECT mediaNote from MediaList where id = :id")
    String findMediaFilter(@Param("id") int id);
}
