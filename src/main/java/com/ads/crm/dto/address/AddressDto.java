package com.ads.crm.dto.address;

public record AddressDto (
        Long id,
        String address,
        String city,
        String state,
        String country,
        String zipCode
){
}
