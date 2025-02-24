package com.ads.crm.service.address;

import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.dto.address.AddressDtoMapper;
import com.ads.crm.model.address.Address;
import com.ads.crm.repository.AddressRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AddressServiceImpl implements AddressService{

    private final AddressRepository addressRepository;
    private final AddressDtoMapper addressDtoMapper;

    public AddressServiceImpl(AddressRepository addressRepository, AddressDtoMapper addressDtoMapper) {
        this.addressRepository = addressRepository;
        this.addressDtoMapper = addressDtoMapper;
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

    @Override
    public List<AddressDto> getAllAddress() {
        return addressRepository.findAll().stream().map(addressDtoMapper::apply).toList();
    }

    private Address fetchAddress(AddressDto addressDto) {
        return addressRepository.fetchAddress(addressDto.address(), addressDto.city(), addressDto.state(), addressDto.country(), addressDto.zipCode()).orElse(null);
    }
}
