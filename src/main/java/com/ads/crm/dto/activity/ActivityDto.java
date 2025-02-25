package com.ads.crm.dto.activity;

import java.time.LocalDate;
import java.util.List;

public record ActivityDto(
        Long id,
        LocalDate date,
        String type,
        String subject,
        String note,
        String documents,
        List<String> participantEmails

) {
}
