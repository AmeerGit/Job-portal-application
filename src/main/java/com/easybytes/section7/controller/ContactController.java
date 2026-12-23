package com.easybytes.section7.controller;

import com.easybytes.section7.dto.ContactDto;
import com.easybytes.section7.dto.ContactRequestDto;
import com.easybytes.section7.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactDto createContact(@RequestBody ContactRequestDto request) {
        return contactService.createContact(request);
    }

    @GetMapping
    public List<ContactDto> getAllContacts() {
        return contactService.getAllContacts();
    }

    @GetMapping("/{id}")
    public ContactDto getContactById(@PathVariable Long id) {
        return contactService.getContactById(id);
    }
}
