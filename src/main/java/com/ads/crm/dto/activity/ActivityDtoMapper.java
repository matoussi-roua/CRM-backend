package com.ads.crm.dto.activity;

import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.contact.Contact;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;

@Service
public class ActivityDtoMapper implements Function<Activity, ActivityDto> {
    @Override
    public ActivityDto apply(Activity activity) {
        List<String> participantEmails = activity.getParticipants() == null || activity.getParticipants().isEmpty() ?
                Collections.emptyList() :
                activity.getParticipants().stream()
                        .map(Contact::getEmail)
                        .toList();
        return new ActivityDto(
                activity.getId(),
                activity.getDate(),
                activity.getType(),
                activity.getSubject(),
                activity.getNote(),
                activity.getDocuments(),
                participantEmails

        );
    }
}
