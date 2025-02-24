package com.ads.crm.service.activity;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.address.AddressDto;
import com.ads.crm.model.address.Address;
import com.ads.crm.model.contact.Contact;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService{

    @Override
    public List<ActivityDto> getAllActivity() {
        return List.of();
    }

    @Override
    public ActivityDto createActivity(ActivityDto activityDto) {
        return null;
    }

    @Override
    public ActivityDto getActivity(ActivityDto activityDto) {
        return null;
    }

    @Override
    public ActivityDto updateActivity(ActivityDto activityDto) {
        return null;
    }

    @Override
    public ActivityDto addParticipantToActivity(Long idActivity, String email) {
        return null;
    }

    @Override
    public ActivityDto addParticipantsToActivity(Long idActivity, List<Contact> participants) {
        return null;
    }

    @Override
    public ActivityDto removeParticipantsFromActivity(Long idActivity, List<Contact> participants) {
        return null;
    }

    @Override
    public String deleteActivity(Long idActivity) {
        return "";
    }
}
