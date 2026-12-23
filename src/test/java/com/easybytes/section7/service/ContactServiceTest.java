package com.easybytes.section7.service;

import com.easybytes.section7.dto.ContactDto;
import com.easybytes.section7.dto.ContactRequestDto;
import com.easybytes.section7.entity.Contact;
import com.easybytes.section7.repository.ContactRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ContactServiceTest {

    @Test
    void createContactSetsServerControlledAuditFields() {
        ContactRepository contactRepository = mock(ContactRepository.class);
        when(contactRepository.save(any(Contact.class))).thenAnswer(invocation -> {
            Contact contact = invocation.getArgument(0);
            contact.setId(1L);
            return contact;
        });

        ContactService contactService = new ContactService(contactRepository);
        ContactDto result = contactService.createContact(new ContactRequestDto(
                "Example User",
                "example@example.com",
                "General Inquiry",
                "I need help with my account.",
                "jobseeker"
        ));

        assertEquals(1L, result.id());
        assertEquals("PUBLIC_FORM", result.createdBy());
        assertEquals("NEW", result.status());
    }
}
