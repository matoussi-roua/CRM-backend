package com.ads.crm.controller.addressController;

import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.address.Address;
import com.ads.crm.service.address.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/address")
public class AddressController {
    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<AddressDto>> getAllAddress() {
        log.info("getAllAddress");
        return ResponseEntity.ok(addressService.getAllAddress());
    }

    @GetMapping("")
    public ResponseEntity<Address> getAddress(@RequestBody AddressDto addressDto) {
        log.info("getAddress");
        return ResponseEntity.ok(addressService.getAddress(addressDto));
    }

    @PostMapping("/create")
    public ResponseEntity<Address> createAddress(@RequestBody AddressDto addressDto) {
        log.info("createAddress");
        return ResponseEntity.ok(addressService.createAddress(addressDto));
    }

}
