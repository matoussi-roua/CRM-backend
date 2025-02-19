package com.ads.crm.dto.contact;

import com.ads.crm.dto.activity.ActivityDtoMapper;
import com.ads.crm.dto.address.AddressDtoMapper;
import com.ads.crm.model.contact.Contact;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class ContactDtoMapper implements Function<Contact, ContactDto> {
    @Override
    public ContactDto apply(Contact contact) {
        return new ContactDto(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone(),
                contact.getCompany(),
                contact.getJobTitle(),
                contact.getContactOwner() == null ? null : contact.getContactOwner().getEmail(),
                new AddressDtoMapper().apply(contact.getAddressContact()),
                contact.getActivitiesToAttend() == null ? null : contact.getActivitiesToAttend().stream().map(new ActivityDtoMapper()).toList()
        );
    }
}
