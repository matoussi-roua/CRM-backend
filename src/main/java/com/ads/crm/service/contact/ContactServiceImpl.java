package com.ads.crm.service.contact;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.dto.address.AddressDtoMapper;
import com.ads.crm.dto.contact.ContactDto;
import com.ads.crm.dto.contact.ContactDtoMapper;
import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.address.Address;
import com.ads.crm.model.contact.Contact;
import com.ads.crm.repository.AddressRepository;
import com.ads.crm.repository.ContactRepository;
import com.ads.crm.service.address.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ContactServiceImpl implements ContactService {


    private final ContactRepository contactRepository;
    private final AddressService addressService;

    private final AddressDtoMapper addressDtoMapper;
    private final ContactDtoMapper contactDtoMapper;
    private final AddressRepository addressRepository;


    public ContactServiceImpl(ContactRepository contactRepository, AddressService addressService, AddressDtoMapper addressDtoMapper, ContactDtoMapper contactDtoMapper, AddressRepository addressRepository) {
        this.contactRepository = contactRepository;
        this.addressService = addressService;
        this.addressDtoMapper = addressDtoMapper;
        this.contactDtoMapper = contactDtoMapper;
        this.addressRepository = addressRepository;
    }

    @Override
    public ContactDto createContact(ContactDto contact) {
        log.info("Attempting to create a new contact with email: {}", contact.email());

        // Check if the email already exists
        if (contactRepository.existsByEmail(contact.email())) {
            log.warn("Contact creation failed - Email already exists: {}", contact.email());
            throw new IllegalStateException("Email already exists");
        }

        // Fetch contact owner if provided
        Contact contactOwner = null;
        if (contact.contactOwnerEmail() != null) {
            log.info("Fetching contact owner with email: {}", contact.contactOwnerEmail());
            contactOwner = contactRepository.fetchByEmail(contact.contactOwnerEmail())
                    .orElseThrow(() -> {
                        log.error("Contact owner not found for email: {}", contact.contactOwnerEmail());
                        return new IllegalStateException("Contact owner not found");
                    });
        }

        // Log address details
        log.info("Processing address for contact: {}", contact.email());
        Address address = Address.builder()
                .city(contact.addressContact().city())
                .state(contact.addressContact().state())
                .country(contact.addressContact().country())
                .zipCode(contact.addressContact().zipCode())
                .adress(contact.addressContact().address())
                .build();

        // Fetch or create the address
        Address fetchedAddress = addressService.getAddress(addressDtoMapper.apply(address));
        if (fetchedAddress == null) {
            log.info("Address not found, creating new address for contact: {}", contact.email());
            fetchedAddress = addressService.createAddress(addressDtoMapper.apply(address));
        } else {
            log.info("Reusing existing address for contact: {}", contact.email());
        }

        // Create new contact entity
        log.info("Creating new contact: {}", contact.email());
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

        // Save and return the new contact
        Contact savedContact = contactRepository.save(newContact);
        log.info("Successfully created contact with email: {}", savedContact.getEmail());

        return contactDtoMapper.apply(savedContact);
    }


    @Override
    public List<ContactDto> filterContacts(String firstName, String lastName, String email,
                                           String phone, String company, String jobTitle) {

        List<Contact> contacts = contactRepository.searchContacts(
                firstName, lastName, email, phone, company, jobTitle
        );

        // Log the result of the repository call
        log.debug("Found {} contacts from repository.", contacts.size());

        // Add a log for the mapping to DTOs
        List<ContactDto> contactDtos = contacts.stream()
                .map(contactDtoMapper::apply)
                .collect(Collectors.toList());

        log.debug("Mapped {} contacts to DTOs.", contactDtos.size());

        return contactDtos;
    }


    @Override
    public ContactDto updateContact(ContactDto contact) {
        log.debug("Starting update process for contact: {}", contact.email());

        // Fetch the existing contact
        log.info("Fetching contact by email: {}", contact.email());
        Contact updatedContact = contactRepository.fetchByEmail(contact.email())
                .orElseThrow(() -> {
                    log.error("Contact not found for email: {}", contact.email());
                    return new IllegalStateException("Contact not found");
                });

        // Fetch the contact owner if provided
        Contact contactOwner = null;
        if (contact.contactOwnerEmail() != null) {
            log.info("Fetching contact owner by email: {}", contact.contactOwnerEmail());
            contactOwner = contactRepository.fetchByEmail(contact.contactOwnerEmail()).orElse(null);

            if (contactOwner == null) {
                log.warn("Contact owner not found for email: {}", contact.contactOwnerEmail());
            }
        }

        // Update contact details
        log.info("Updating contact details for: {}", contact.email());
        updatedContact.setFirstName(contact.firstName());
        updatedContact.setLastName(contact.lastName());
        updatedContact.setPhone(contact.phone());
        updatedContact.setCompany(contact.company());
        updatedContact.setJobTitle(contact.jobTitle());

        // Update contact's address
        if (updatedContact.getAddressContact() != null && contact.addressContact() != null) {
            Address updatedAddress = updatedContact.getAddressContact();
            updatedAddress.setAdress(contact.addressContact().address());
            updatedAddress.setCity(contact.addressContact().city());
            updatedAddress.setState(contact.addressContact().state());
            updatedAddress.setZipCode(contact.addressContact().zipCode());
            updatedAddress.setCountry(contact.addressContact().country());

            updatedContact.setAddressContact(updatedAddress);
        }

        // Explicitly update contact owner, even if null
        updatedContact.setContactOwner(contactOwner);
        log.debug("Updated contact owner for {}: {}", contact.email(),
                (contactOwner != null ? contactOwner.getEmail() : "None"));

        // Save the updated contact
        log.info("Saving updated contact with email: {}", updatedContact.getEmail());
        addressRepository.save(updatedContact.getAddressContact()); // Ensure address persistence
        Contact savedContact = contactRepository.save(updatedContact);

        log.info("Successfully updated contact: {}", savedContact.getEmail());
        return contactDtoMapper.apply(savedContact);
    }

    @Override
    public List<ContactDto> getAllContacts() {
        log.debug("Fetching all contacts");
        return contactRepository.findAll().stream().map(contactDtoMapper::apply).collect(Collectors.toList());
    }

    @Override
    public ResponseEntity<String> deleteContactByEmail(String email) {
        if (contactRepository.existsByEmail(email)) {
            Contact contact = fetchContactByEmail(email);
            contact.setAddressContact(null);
            contactRepository.deleteByEmail(email);
            return ResponseEntity.ok("Deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Contact not found");
        }
    }

    @Override
    public ContactDto getContactByEmail(String email) {
        return contactDtoMapper.apply(fetchContactByEmail(email));
    }

    @Override
    public Contact fetchContactByEmail(String email) {
        return contactRepository.fetchByEmail(email).orElseThrow(() -> new IllegalStateException("Contact not found"));
    }

    @Override
    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }


    @Override
    public List<ContactDto> filterContactByValue(String value) {
        if (value == null || value.isEmpty()) {
            return getAllContacts();
        }

        List<Contact> contacts = contactRepository.searchContactsByValue(
                value
        );

        // Log the result of the repository call
        log.debug("Found {} contacts from repository.", contacts.size());

        // Add a log for the mapping to DTOs
        List<ContactDto> contactDtos = contacts.stream()
                .map(contactDtoMapper::apply)
                .collect(Collectors.toList());

        log.debug("Mapped {} contacts to DTOs.", contactDtos.size());

        return contactDtos;
    }
}
