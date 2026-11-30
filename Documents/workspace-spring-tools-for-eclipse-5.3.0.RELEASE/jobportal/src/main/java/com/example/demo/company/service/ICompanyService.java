package com.example.demo.company.service;

import java.util.List;

import com.example.demo.DTO.CompanyDTO;
import com.example.demo.entity.Company;

public interface ICompanyService {
	
	public List<CompanyDTO> getAllCompanies();
	
	boolean createCompany(CompanyDTO companyDTO);
	
	 public List<CompanyDTO> getAllCompaniesForAdmin();
	 
	 boolean updateCompanyDetails(Long id, CompanyDTO companyDTO);
	 
	 void deleteCompanyById(Long id);
}
