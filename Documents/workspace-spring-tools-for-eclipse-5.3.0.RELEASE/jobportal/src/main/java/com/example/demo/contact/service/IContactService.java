package com.example.demo.contact.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.DTO.ContactRequestDto;
import com.example.demo.DTO.ContactResponseDto;

public interface IContactService {
	
	boolean saveContact(ContactRequestDto contactRequestDto);
	
	List<ContactResponseDto> fetchNewContactMsgs(String status);
	
	List<ContactResponseDto> fetchNewContactMsgsWithSort(String sortBy, String sortDir);
	
	Page<ContactResponseDto> fetchNewContactMsgsWithPaginationAndSort(int pageNumber, int size,String sortBy, String sortDir);
	
	boolean closeContactMsg (Long id, String status);



}
