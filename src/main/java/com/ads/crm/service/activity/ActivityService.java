package com.ads.crm.service.activity;

import com.ads.crm.dto.activity.ActivityDto;

import java.util.List;

public interface ActivityService {
    List<ActivityDto> getAllActivity();

    ActivityDto createActivity(ActivityDto activityDto);

    ActivityDto getActivityById(Long idActivity);

    ActivityDto updateActivity(ActivityDto activityDto);

    ActivityDto addParticipantToActivity(Long idActivity, String email);

    ActivityDto addParticipantsToActivity(Long idActivity, List<String> emails);

    ActivityDto removeParticipantsFromActivity(Long idActivity, List<String> emails);

    String deleteActivity(Long idActivity);
}
