package com.ads.crm.dto.address;

import com.ads.crm.model.address.Address;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class AddressDtoMapper implements Function<Address, AddressDto> {
    @Override
    public AddressDto apply(Address address) {
        return new AddressDto(
                address.getId(),
                address.getAdress(),
                address.getCity(),
                address.getState(),
                address.getCountry(),
                address.getZipCode()
        );
    }
}
