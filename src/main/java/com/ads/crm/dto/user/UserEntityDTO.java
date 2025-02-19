package com.ads.crm.dto.user;


import com.ads.crm.model.role.Role;

import java.util.Date;
import java.util.UUID;

public record UserEntityDTO (
        UUID id,
        String firstName,
        String lastName,
        String email,
        String address,
        String phoneNumber,
        Date creationDate,
        boolean isEnabled,
        Role role
){
}
