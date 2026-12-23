package com.easybytes.section7.service;

import com.easybytes.section7.dto.ContactDto;
import com.easybytes.section7.dto.ContactRequestDto;
import com.easybytes.section7.entity.Contact;
import com.easybytes.section7.exception.ResourceNotFoundException;
import com.easybytes.section7.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ContactService {

    private static final String PUBLIC_FORM_ACTOR = "PUBLIC_FORM";

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public ContactDto createContact(ContactRequestDto request) {
        Contact contact = new Contact();
        contact.setCreatedBy(PUBLIC_FORM_ACTOR);
        contact.setName(request.name());
        contact.setEmail(request.email());
        contact.setSubject(request.subject());
        contact.setMessage(request.message());
        contact.setUserType(request.userType());
        contact.setCreatedAt(Instant.now());
        contact.setStatus("NEW");

        Contact savedContact = contactRepository.save(contact);

        return convertToDto(savedContact);
    }

    public List<ContactDto> getAllContacts() {
        return contactRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public ContactDto getContactById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Contact not found with id: " + id
                ));

        return convertToDto(contact);
    }

    private ContactDto convertToDto(Contact contact) {
        return new ContactDto(
                contact.getId(),
                contact.getCreatedAt(),
                contact.getCreatedBy(),
                contact.getEmail(),
                contact.getMessage(),
                contact.getName(),
                contact.getStatus(),
                contact.getSubject(),
                contact.getUpdatedAt(),
                contact.getUpdatedBy(),
                contact.getUserType()
        );
    }
}
