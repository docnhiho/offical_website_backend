package com.example.livi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livi.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {
	List<Contact> findByLang(String lang);
}
