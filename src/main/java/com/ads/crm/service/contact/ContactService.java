package com.ads.crm.service.contact;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.model.contact.Contact;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ContactService {

    ContactDto createContact(ContactDto contact);
    List<ContactDto> filterContacts(
            final String firstName,
            final String lastName,
            final String email,
            final String phone,
            final String company,
            final String jobTitle
    );


    ContactDto updateContact(ContactDto contact);

    List<ContactDto> getAllContacts();

    ResponseEntity<String> deleteContactByEmail(String email);

    ContactDto getContactByEmail(String email);

    Contact fetchContactByEmail(String email);

    Contact saveContact(Contact contact);

    List<ContactDto> filterContactByValue(String value);
}
