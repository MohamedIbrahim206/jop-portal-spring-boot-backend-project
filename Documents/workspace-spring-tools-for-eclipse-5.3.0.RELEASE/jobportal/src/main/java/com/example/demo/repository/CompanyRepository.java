package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
	
	
	@Query("select distinct c from Company c join fetch c.jobs j where j.status =:status")
	public List<Company> findAllWithJobsByStatus(@Param("status") String status);
	
	@Query(value = """
		    SELECT DISTINCT c.*
		    FROM companies c
		    JOIN jobs j ON j.company_id = c.id
		    WHERE j.status = :status
		    """, nativeQuery = true)
		List<Company> findAllWithJobsByStatusNative(@Param("status") String status);
	

}
