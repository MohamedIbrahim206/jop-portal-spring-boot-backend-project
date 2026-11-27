package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
	
	List<Contact> findByStatus(String status);
	
	List<Contact> findByStatus(String status, Sort sort);
	
	Page<Contact> findByStatus(String status, Pageable page);


	

}
