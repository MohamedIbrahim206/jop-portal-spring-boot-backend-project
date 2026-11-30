package com.example.demo.contact.service.imp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DTO.ContactRequestDto;
import com.example.demo.DTO.ContactResponseDto;
import com.example.demo.constants.ApplicationConstants;
import com.example.demo.contact.service.IContactService;
import com.example.demo.entity.Contact;
import com.example.demo.repository.ContactRepository;
import com.example.demo.security.util.ApplicationUtility;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ContactServiceImpl implements IContactService {

	private final ContactRepository contactRepository;

	@Override
	@Transactional
	public boolean saveContact(ContactRequestDto contactRequestDto) {
		boolean result = false;

		Contact contact = contactRepository.save(transformToEntity(contactRequestDto));

		if (contact != null && contact.getId() != null) {
			result = true;
		}
		return result;
	}

	private Contact transformToEntity(ContactRequestDto contactRequestDto) {

		Contact contact = new Contact();

		BeanUtils.copyProperties(contactRequestDto, contact);
//		contact.setCreatedAt(Instant.now());
//		contact.setCreatedBy("System");
		contact.setStatus(ApplicationConstants.NEW_MESSAGE);
		return contact;
	}

	@Override
	public List<ContactResponseDto> fetchNewContactMsgs(String status) {
		List<Contact> contacts = contactRepository.findByStatus(ApplicationConstants.NEW_MESSAGE);
		
		List<ContactResponseDto> responseDtos = contacts.stream()
				.map(this::transformToDto)
				.collect(Collectors.toList());
		return responseDtos;
	}
	
	private ContactResponseDto transformToDto(Contact contact) {
      ContactResponseDto contactResponseDto = new ContactResponseDto(contact.getId(),
              contact.getName(), contact.getEmail(), contact.getUserType(), contact.getSubject(),
              contact.getMessage(), contact.getStatus(), contact.getCreatedAt()
    		  );
      return contactResponseDto;
    }

	@Override
	public List<ContactResponseDto> fetchNewContactMsgsWithSort(String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
		
		List<Contact> contacts = contactRepository.findByStatus(
                ApplicationConstants.NEW_MESSAGE, sort);
        List<ContactResponseDto> responseDtos = contacts.stream()
                .map(this::transformToDto)
                .collect(Collectors.toList());
        return responseDtos;
	}

	@Override
	public Page<ContactResponseDto> fetchNewContactMsgsWithPaginationAndSort(int pageNumber, int pageSize, String sortBy,
			String sortDir) {
		// Create Sort object based on sortBy and sortDir parameters
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        
        // Create Pageable object with page number, page size, and sorting
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        
        // Fetch paginated and sorted contacts from repository
        Page<Contact> contactPage = contactRepository.findByStatus(
                ApplicationConstants.NEW_MESSAGE, pageable);

        // Transform Contact entities to ContactResponseDto
        Page<ContactResponseDto> responseDtoPage = contactPage.map(this::transformToDto);
        return responseDtoPage;

	}

	@Override
	@Transactional
	public boolean closeContactMsg(Long id, String status) {
		 // 1 - Update Status
        // 2 - Insert in another table
        // 3 - To delete the record
        int updatedRows = contactRepository.updateStatusById(status, id, ApplicationUtility.getLoggedInUser());
        return updatedRows > 0;
	}

}
