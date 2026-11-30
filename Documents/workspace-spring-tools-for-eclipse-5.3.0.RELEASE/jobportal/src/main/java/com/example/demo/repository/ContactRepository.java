package com.example.demo.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
	
	List<Contact> findByStatus(String status);
	
	List<Contact> findByStatus(String status, Sort sort);
	
	Page<Contact> findByStatus(String status, Pageable page);
	
	
	@Modifying
	@Query("update Contact c set c.status = :status, c.updatedAt = CURRENT_TIMESTAMP, c.updatedBy = :updatedBy WHERE c.id = :id")
	int updateStatusById(@Param("status") String status, @Param("id") Long id,
            @Param("updatedBy") String updatedBy);
 
	

}
