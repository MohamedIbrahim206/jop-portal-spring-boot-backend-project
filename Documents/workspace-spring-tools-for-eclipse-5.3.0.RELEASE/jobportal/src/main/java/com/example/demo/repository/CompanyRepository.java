package com.example.demo.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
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
	
	@Query("update Company c set c.name = :name,c.logo = :logo, c.industry = :industry, c.size = :size,  c.rating = :rating, "
			+ "c.locations = :locations,"
			+ "c.founded = :founded, c.description = :description,c.employees = :employees,c.website = :website where c.id = :id")
		
	 @Modifying(clearAutomatically = true, flushAutomatically = true)
	    int updateCompanyDetails(
	            @Param("id") Long id,
	            @Param("name") String name,
	            @Param("logo") String logo,
	            @Param("industry") String industry,
	            @Param("size") String size,
	            @Param("rating") BigDecimal rating,
	            @Param("locations") String locations,
	            @Param("founded") Integer founded,
	            @Param("description") String description,
	            @Param("employees") Integer employees,
	            @Param("website") String website
	    );
	

}
