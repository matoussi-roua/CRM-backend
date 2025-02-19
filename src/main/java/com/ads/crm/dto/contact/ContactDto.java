package com.ads.crm.dto.contact;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.activity.Activity;
import jakarta.validation.constraints.Email;

import java.util.List;

public record ContactDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String company,
        String jobTitle,
        String contactOwnerEmail,
        AddressDto addressContact,
        List<ActivityDto> activityDtoList

) {
}
