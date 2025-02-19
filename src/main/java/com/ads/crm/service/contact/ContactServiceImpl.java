package com.ads.crm.service.contact;

import com.ads.crm.dto.address.AddressDtoMapper;
import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.dto.contact.ContactDtoMapper;
import com.ads.crm.model.address.Address;
import com.ads.crm.model.contact.Contact;
import com.ads.crm.repository.ContactRepository;
import com.ads.crm.service.address.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ContactServiceImpl implements ContactService{


    private final ContactRepository contactRepository;
    private final AddressService addressService;

    private final AddressDtoMapper addressDtoMapper;
    private final ContactDtoMapper contactDtoMapper;


    public ContactServiceImpl(ContactRepository contactRepository, AddressService addressService, AddressDtoMapper addressDtoMapper, ContactDtoMapper contactDtoMapper) {
        this.contactRepository = contactRepository;
        this.addressService = addressService;
        this.addressDtoMapper = addressDtoMapper;
        this.contactDtoMapper = contactDtoMapper;
    }

    @Override
    public ContactDto createContact(ContactDto contact) {

        if(contactRepository.existsByEmail(contact.email())){
            throw new IllegalStateException("Email already exists");
        }

        Contact contactOwner = null;
        log.info("Contact owner email: {}", contact.contactOwnerEmail());
        if(contact.contactOwnerEmail() != null){
            contactOwner = contactRepository.fetchByEmail(contact.contactOwnerEmail()).orElseThrow(
                    () -> new IllegalStateException("Contact owner not found")
            );
        }

        Address address = Address.builder()
                .city(contact.addressContact().city())
                .state(contact.addressContact().state())
                .country(contact.addressContact().country())
                .zipCode(contact.addressContact().zipCode())
                .adress(contact.addressContact().address())
                .build();


        Address fetchedAddress = addressService.getAddress(addressDtoMapper.apply(address));

        if(fetchedAddress == null){
            fetchedAddress = addressService.createAddress(addressDtoMapper.apply(address));
        }



        Contact newContact = Contact.builder()
                .email(contact.email())
                .firstName(contact.firstName())
                .lastName(contact.lastName())
                .phone(contact.phone())
                .company(contact.company())
                .jobTitle(contact.jobTitle())
                .contactOwner(contactOwner)
                .addressContact(fetchedAddress)
                .build();

        return contactDtoMapper.apply(contactRepository.save(newContact));

    }

    @Override
    public List<ContactDto> filterContacts(String firstName, String lastName, String email, String phone) {
        return null;
    }
}
