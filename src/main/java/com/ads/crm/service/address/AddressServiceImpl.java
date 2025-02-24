package com.ads.crm.service.address;

import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.address.Address;
import com.ads.crm.repository.AddressRepository;
import org.springframework.stereotype.Service;


@Service
public class AddressServiceImpl implements AddressService{

    private final AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public Address createAddress(AddressDto address) {
        Address newAddress = Address.builder()
                .adress(address.address())
                .city(address.city())
                .state(address.state())
                .country(address.country())
                .zipCode(address.zipCode())
                .build();

        return addressRepository.save(newAddress);
    }

    @Override
    public Address getAddress(AddressDto address) {
        return fetchAddress(address);
    }


    private Address fetchAddress(AddressDto addressDto) {
        return addressRepository.fetchAddress(addressDto.address(), addressDto.city(), addressDto.state(), addressDto.country(), addressDto.zipCode()).orElse(null);
    }

}
