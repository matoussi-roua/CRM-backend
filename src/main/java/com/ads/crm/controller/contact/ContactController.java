package com.ads.crm.controller.contact;

import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.service.contact.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }



    @PostMapping()
    public ResponseEntity<ContactDto> createContact(@RequestBody ContactDto contact){
        return ResponseEntity.ok(contactService.createContact(contact));
    }
}
