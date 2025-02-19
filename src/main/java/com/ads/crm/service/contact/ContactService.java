package com.ads.crm.service.contact;

import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.model.contact.Contact;

import java.util.List;

public interface ContactService {

    ContactDto createContact(ContactDto contact);
    List<ContactDto> filterContacts(
            final String firstName,
            final String lastName,
            final String email,
            final String phone
    );


}
