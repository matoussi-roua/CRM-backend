package com.ads.crm.service.activity;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.address.Address;
import com.ads.crm.model.contact.Contact;

import java.util.List;

public interface ActivityService {
    List<ActivityDto> getAllActivity();

    ActivityDto createActivity(ActivityDto activityDto);

    ActivityDto getActivity(ActivityDto activityDto);

    ActivityDto updateActivity(ActivityDto activityDto);

    ActivityDto addParticipantToActivity(Long idActivity, String email);

    ActivityDto addParticipantsToActivity(Long idActivity, List<Contact> participants);

    ActivityDto removeParticipantsFromActivity(Long idActivity, List<Contact> participants);

    String deleteActivity(Long idActivity);
}
