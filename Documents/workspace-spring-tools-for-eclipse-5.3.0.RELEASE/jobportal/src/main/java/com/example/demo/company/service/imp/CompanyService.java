package com.example.demo.company.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DTO.CompanyDTO;
import com.example.demo.DTO.JobDto;
import com.example.demo.company.service.ICompanyService;
import com.example.demo.constants.ApplicationConstants;
import com.example.demo.entity.Company;
import com.example.demo.entity.Job;
import com.example.demo.repository.CompanyRepository;

@Service
public class CompanyService implements ICompanyService {

	private final CompanyRepository companyRepository;

	public CompanyService(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}

	@Override
	public List<CompanyDTO> getAllCompanies() {
		List<Company> result =  companyRepository.findAllWithJobsByStatus(ApplicationConstants.ACTIVE_STATUS);
		return result.stream().map(this::transformCompanyToDto).collect(Collectors.toList());
		 
	}

	private CompanyDTO transformCompanyToDto(Company company) {
		
		 List<JobDto> jobDtos = company.getJobs().stream()
	                .map(this::transformJobToDto)
	                .collect(Collectors.toList());
	                
		 return new CompanyDTO(company.getId(), company.getName(), company.getLogo(),
	                company.getIndustry(), company.getSize(), company.getRating(),
	                company.getLocations(), company.getFounded(), company.getDescription(),
	                company.getEmployees(), company.getWebsite(), company.getCreatedAt(),jobDtos);
	}
	
	
	private JobDto transformJobToDto(Job job) {
        return new JobDto(
                job.getId(),
                job.getTitle(),
                job.getCompany().getId(),
                job.getCompany().getName(),
                job.getCompany().getLogo(),
                job.getLocation(),
                job.getWorkType(),
                job.getJobType(),
                job.getCategory(),
                job.getExperienceLevel(),
                job.getSalaryMin(),
                job.getSalaryMax(),
                job.getSalaryCurrency(),
                job.getSalaryPeriod(),
                job.getDescription(),
                job.getRequirements(),
                job.getBenefits(),
                job.getPostedDate(),
                job.getApplicationDeadline(),
                job.getApplicationsCount(),
                job.getFeatured(),
                job.getUrgent(),
                job.getRemote(),
                job.getStatus()
        );
    }

	@Override
	public boolean createCompany(CompanyDTO companyDTO) {
		
		Company company = transformCompanyDtoToEntity(companyDTO);
		Company savedCompany = companyRepository.save(company);
		return savedCompany.getId() != null && savedCompany.getId() > 0;
	}
	
	private Company transformCompanyDtoToEntity(CompanyDTO companyDto) {
		
		Company company = new Company();
        BeanUtils.copyProperties(companyDto, company);
        return company;
	}

	@Override
	public List<CompanyDTO> getAllCompaniesForAdmin() {
		List<Company> companyList = companyRepository.findAll();
		List<CompanyDTO> companyDTOList =  companyList.stream().map(this::transformCompanyToDtoForAdmin).collect(Collectors.toList());
		return companyDTOList;
		
		
	}
	
	private CompanyDTO transformCompanyToDtoForAdmin(Company company) {
        return new CompanyDTO(company.getId(), company.getName(), company.getLogo(),
                company.getIndustry(), company.getSize(), company.getRating(),
                company.getLocations(), company.getFounded(), company.getDescription(),
                company.getEmployees(), company.getWebsite(), company.getCreatedAt(),null);
    }

	@Transactional
	@Override
	public boolean updateCompanyDetails(Long id, CompanyDTO companyDto) {
		
		 int updatedRecords = companyRepository.updateCompanyDetails(
	                id,companyDto.name(),companyDto.logo(),
	                companyDto.industry(),companyDto.size(),companyDto.rating(),
	                companyDto.locations(),companyDto.founded(),companyDto.description(),
	                companyDto.employees(),companyDto.website()
	        );
		 
		 return updatedRecords >0;
		
		
	}
	
	   @Transactional
	    @Override
	    public void deleteCompanyById(Long id) {
	        companyRepository.deleteById(id);
	    }
	
	



}
