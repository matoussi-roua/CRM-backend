package com.ads.crm.dto.activity;

import com.ads.crm.model.activity.Activity;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class ActivityDtoMapper implements Function<Activity, ActivityDto> {
    @Override
    public ActivityDto apply(Activity activity) {
        return new ActivityDto(
                activity.getId(),
                activity.getDate(),
                activity.getType(),
                activity.getSubject(),
                activity.getNote(),
                activity.getDocuments()
        );
    }
}
