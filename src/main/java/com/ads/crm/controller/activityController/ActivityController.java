package com.ads.crm.controller.activityController;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.model.contact.Contact;
import com.ads.crm.service.activity.ActivityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/activity")
public class ActivityController {
    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ActivityDto>> getAllActivity() {
        log.info("getAllAddress");
        return ResponseEntity.ok(activityService.getAllActivity());
    }

    @GetMapping("")
    public ResponseEntity<ActivityDto> getActivity(@RequestBody ActivityDto activityDto) {
        log.info("getAddress");
        return ResponseEntity.ok(activityService.getActivity(activityDto));
    }

    @PostMapping("/create")
    public ResponseEntity<ActivityDto> createActivity(@RequestBody ActivityDto activityDto) {
        log.info("createAddress");
        return ResponseEntity.ok(activityService.createActivity(activityDto));
    }

    @PutMapping("/update")
    public ResponseEntity<ActivityDto> updateActivity(@RequestBody ActivityDto activityDto) {
        log.info("updateAddress");
        return ResponseEntity.ok(activityService.updateActivity(activityDto));

    }

    @PutMapping("/add/participant/{idActivity}/{email}")
    public ResponseEntity<ActivityDto> addParticipantToActivity(@PathVariable Long idActivity, @PathVariable String email) {
        log.info("add Participant To Activity");
        return ResponseEntity.ok(activityService.addParticipantToActivity(idActivity, email));
    }

    @PutMapping("/add/participants/{idActivity}")
    public ResponseEntity<ActivityDto> addParticipantsToActivity(@PathVariable Long idActivity, @RequestBody List<Contact> participants) {
        log.info("add Participants To Activity");
        return ResponseEntity.ok(activityService.addParticipantsToActivity(idActivity, participants));
    }


    @PutMapping("/remove/participants/{idActivity}")
    public ResponseEntity<ActivityDto> removeParticipantsFromActivity(@PathVariable Long idActivity, @RequestBody List<Contact> participants) {
        log.info("remove Participants From Activity");
        return ResponseEntity.ok(activityService.removeParticipantsFromActivity(idActivity, participants));
    }

    @DeleteMapping("/delete/{idActivity}")
    public ResponseEntity<String> deleteActivity(@PathVariable Long idActivity) {
        log.info("deleteAddress");
        return ResponseEntity.ok(activityService.deleteActivity(idActivity));
    }

}
