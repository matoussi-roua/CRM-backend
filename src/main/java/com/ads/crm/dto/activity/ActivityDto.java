package com.ads.crm.dto.activity;

import java.time.LocalDate;

public record ActivityDto(
        Long id,
        LocalDate date,
        String type,
        String subject,
        String note,
        String documents
) {
}
