package com.ads.crm.controller.contact;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.service.contact.ContactService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/v1/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }


    @PostMapping("/create")
    public ResponseEntity<ContactDto> createContact(@RequestBody ContactDto contact) {
        return ResponseEntity.ok(contactService.createContact(contact));
    }

    @PutMapping("/update")
    public ResponseEntity<ContactDto> updateContact(@RequestBody ContactDto contact) {
        return ResponseEntity.ok(contactService.updateContact(contact));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ContactDto>> getAllContacts() {
        return ResponseEntity.ok(contactService.getAllContacts());

    }
    @GetMapping("/{email}")
    public ResponseEntity<ContactDto> getContactByEmail(@PathVariable(name = "email") String email) {
        return ResponseEntity.ok(contactService.getContactByEmail(email));
    }
    @DeleteMapping("/delete/{email}")
    public ResponseEntity<String> deleteContactByEmail(@PathVariable(name = "email") String email) {
        return contactService.deleteContactByEmail(email);
    }
    @GetMapping("/filter")
    public ResponseEntity<List<ContactDto>> filterContact(
            @RequestParam(name = "firstName", required = false) String firstName,
            @RequestParam(name = "lastName", required = false) String lastName,
            @RequestParam(name = "email", required = false) String email,
            @RequestParam(name = "phone", required = false) String phone,
            @RequestParam(name = "company", required = false) String company,
            @RequestParam(name = "jobTitle", required = false) String jobTitle
    ) {
        log.info("Received filter parameters - firstName: {}, lastName: {}, email: {}, phone: {}, company: {}, jobTitle: {}",
                firstName, lastName, email, phone, company, jobTitle);

        return ResponseEntity.ok(contactService.filterContacts(
                firstName, lastName, email, phone, company, jobTitle
        ));
    }
    @GetMapping("/filter/{value}")
    public ResponseEntity<List<ContactDto>> filterContactByValue(@PathVariable(name = "value") String value
    ) {
        log.info("Received filter parameters - value: {}", value);

        return ResponseEntity.ok(contactService.filterContactByValue(value)
        );
    }

}


