package com.example.demo.user.service.imp;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DTO.UserDto;
import com.example.demo.constants.ApplicationConstants;
import com.example.demo.entity.Company;
import com.example.demo.entity.JobPortalUser;
import com.example.demo.entity.Role;
import com.example.demo.repository.CompanyRepository;
import com.example.demo.repository.JobPortalUserRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.user.service.IUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements IUserService{

	private final JobPortalUserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CompanyRepository companyRepository;
    
    
	@Override
	public Optional<UserDto> searchUserByEmail(String email) {
		 return userRepository.findByEmail(email)
	                .map(this::mapToUserDto);
	}

	@Transactional
	@Override
	public UserDto elevateToEmployer(Long userId) {
		JobPortalUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        // Check if user is already an employer
        if (ApplicationConstants.ROLE_EMPLOYER.equals(user.getRole().getName())) {
            return mapToUserDto(user);
        }
        // Check if user is already an admin
        if (ApplicationConstants.ROLE_ADMIN.equals(user.getRole().getName())) {
            throw new RuntimeException("Cannot elevate admin user to employer role");
        }

        // Find ROLE_EMPLOYER
        Role employerRole = roleRepository.findByName(ApplicationConstants.ROLE_EMPLOYER)
                .orElseThrow(() -> new RuntimeException("ROLE_EMPLOYER not found"));
        user.setRole(employerRole);
   
        return mapToUserDto(user);
	}

	@Transactional
	@Override
	public UserDto assignCompanyToEmployer(Long userId, Long companyId) {
		 JobPortalUser user = userRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
	        // Verify user is an employer
	        if (!ApplicationConstants.ROLE_EMPLOYER.equals(user.getRole().getName())) {
	            throw new RuntimeException("User must be an employer to be assigned to a company");
	        }
	        Company company = companyRepository.findById(companyId)
	                .orElseThrow(() -> new RuntimeException("Company not found with ID: " + companyId));
	        user.setCompany(company);
	        return mapToUserDto(user);
	}

	 private UserDto mapToUserDto(JobPortalUser user) {
	        UserDto dto = new UserDto();
	        BeanUtils.copyProperties(user, dto);
	        dto.setUserId(user.getId());
	        dto.setRole(user.getRole() != null ? user.getRole().getName() : null);
	        dto.setCompanyId(user.getCompany() != null ? user.getCompany().getId() : null);
	        dto.setCompanyName(user.getCompany() != null ? user.getCompany().getName() : null);
	        return dto;
	    }
	
	
}
