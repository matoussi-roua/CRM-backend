package com.ads.crm.service.activity;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.dto.activity.ActivityDtoMapper;
import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.contact.Contact;
import com.ads.crm.repository.ActivityRepository;
import com.ads.crm.service.contact.ContactService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ActivityServiceImpl implements ActivityService {

    private final ActivityRepository activityRepository;
    private final ActivityDtoMapper activityDtoMapper;
    private final ContactService contactService;

    public ActivityServiceImpl(ActivityRepository activityRepository, ActivityDtoMapper activityDtoMapper, ContactService contactService) {
        this.activityRepository = activityRepository;
        this.activityDtoMapper = activityDtoMapper;
        this.contactService = contactService;
    }

    @Override
    public List<ActivityDto> getAllActivity() {
        return activityRepository.findAll().stream().map(activityDtoMapper).collect(Collectors.toList());
    }

    @Override
    public ActivityDto createActivity(ActivityDto activityDto) {
        log.info("Attempting to look for participants");
        // Fetch contacts based on the provided emails
        List<Contact> participants = activityDto.participantEmails().stream()
                .map(contactService::fetchContactByEmail) // Fetch each contact by email
                .filter(Objects::nonNull) // Ensure only existing contacts are added
                .toList();

        log.info("Attempting to create activity");
        Activity activity = Activity.builder()
                .date(activityDto.date())
                .type(activityDto.type())
                .subject(activityDto.subject())
                .note(activityDto.note())
                .documents(activityDto.documents())
                .participants(participants)
                .build();

        Activity savedActivity= activityRepository.save(activity);
        log.info("Created activity with id {}", activity.getId());

        // Update each contact's activity list (if necessary)
        participants.forEach(contact -> {
            contact.getActivitiesToAttend().add(savedActivity);
            contactService.saveContact(contact);
        });

        return activityDtoMapper.apply(savedActivity);    }

    @Override
    public ActivityDto getActivityById(Long idActivity) {
        return activityDtoMapper.apply(fetchActivityById(idActivity));
    }

    @Override
    public ActivityDto updateActivity(ActivityDto activityDto) {
        log.info("Attempting to find the activity");
        Activity activity = fetchActivityById(activityDto.id());

        if (activity != null) {
            activity.setDate(activityDto.date());
            activity.setType(activityDto.type());
            activity.setSubject(activityDto.subject());
            activity.setNote(activityDto.note());
            activity.setDocuments(activityDto.documents());
            return activityDtoMapper.apply(activityRepository.save(activity));
        } else {
            throw new IllegalStateException("Activity not found");
        }
    }


    @Override
    public ActivityDto addParticipantToActivity(Long idActivity, String email) {
        Contact contact = contactService.fetchContactByEmail(email);
        Activity activity = fetchActivityById(idActivity);
        if (contact == null) {
            throw new IllegalStateException("Contact with email " + email + " not found");
        }
        if (activity == null) {
            throw new IllegalStateException("Activity with id " + idActivity + " not found");
        }
        if (activity.getParticipants().contains(contact)) {
            throw new IllegalStateException("Participant already added to this activity");
        }

        activity.getParticipants().add(contact);
        contact.getActivitiesToAttend().add(activity);

        // Save both entities
        activityRepository.save(activity);
        contactService.saveContact(contact); // You need a method to save contact

        return activityDtoMapper.apply(activity);

    }

    @Override
    public ActivityDto addParticipantsToActivity(Long idActivity, List<String> emails) {
        Activity activity = fetchActivityById(idActivity);

        // Fetch contacts based on the provided emails
        List<Contact> participants = emails.stream()
                .map(contactService::fetchContactByEmail) // Fetch each contact by email
                .filter(Objects::nonNull) // Ensure only existing contacts are added
                .filter(contact -> !activity.getParticipants().contains(contact)) // Filter out already existing participants
                .toList();

        activity.getParticipants().addAll(participants);

        // Update each contact's activity list (if necessary)
        participants.forEach(contact -> contact.getActivitiesToAttend().add(activity));

        activityRepository.save(activity);

        return activityDtoMapper.apply(activity);
    }

    @Override
    public ActivityDto removeParticipantsFromActivity(Long idActivity, List<String> emails) {
        Activity activity = fetchActivityById(idActivity);

        if (activity == null) {
            throw new IllegalStateException("Activity not found");
        }
        List<Contact> participants = emails.stream()
                .map(contactService::fetchContactByEmail) // Fetch each contact by email
                .filter(Objects::nonNull) // Ensure only existing contacts are added
                .toList();

        for (Contact contact : participants) {
            activity.getParticipants().remove(contact);
            contact.getActivitiesToAttend().remove(activity);
            contactService.saveContact(contact); // Save changes to contact
        }

        activityRepository.save(activity);
        return activityDtoMapper.apply(activity);
    }


    @Override
    public String deleteActivity(Long idActivity) {
        Activity activity = fetchActivityById(idActivity);

        if (activity == null) {
            return "Activity not found";
        }

        // Remove activity from each participant's list
        for (Contact contact : activity.getParticipants()) {
            contact.getActivitiesToAttend().remove(activity);
            contactService.saveContact(contact); // Save updated contact
        }

        // Clear the participant list in the activity before deletion
        activity.getParticipants().clear();
        activityRepository.save(activity); // Ensure consistency before deletion

        // Delete the activity
        activityRepository.delete(activity);

        return "Deleted Successfully";
    }


    public Activity fetchActivityById(Long idActivity) {
        return activityRepository.findById(idActivity).orElseThrow(() -> new IllegalStateException("Activity not found"));
    }

    @Override
    public List<ActivityDto> filterActivity(LocalDate date, String type, String subject,
                                            String note) {

        List<Activity> activities = activityRepository.searchActivities(
                date, type, subject, note
        );

        // Log the result of the repository call
        log.debug("Found {} contacts from repository.", activities.size());

        // Add a log for the mapping to DTOs
        List<ActivityDto> activityDtos = activities.stream()
                .map(activityDtoMapper::apply)
                .collect(Collectors.toList());

        log.debug("Mapped {} contacts to DTOs.", activityDtos.size());

        return activityDtos;
    }

    @Override
    public List<ActivityDto> filterActivityByValue(String value) {
        if (value == null || value.isEmpty()) {
            return getAllActivity();
        }

        List<Activity> activities = activityRepository.searchActivitiesByValue(
                value
        );

        // Log the result of the repository call
        log.debug("Found {} contacts from repository.", activities.size());

        // Add a log for the mapping to DTOs
        List<ActivityDto> activityDtos = activities.stream()
                .map(activityDtoMapper::apply)
                .collect(Collectors.toList());

        log.debug("Mapped {} contacts to DTOs.", activityDtos.size());

        return activityDtos;
    }


}
