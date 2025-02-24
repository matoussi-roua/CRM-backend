package com.ads.crm.service.address;


import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.address.Address;

import java.util.List;

public interface AddressService {

    Address createAddress(AddressDto address);
    Address getAddress(AddressDto address);

    List<AddressDto> getAllAddress();
}
