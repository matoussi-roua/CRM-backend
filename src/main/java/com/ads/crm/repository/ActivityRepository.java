package com.ads.crm.repository;

import com.ads.crm.dto.activity.ActivityDto;
import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.contact.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    @Transactional
    @Modifying
    @Query(value = "DELETE FROM Activity A WHERE A.id = :id")
    void deleteActivityById(@Param("id") long id);

    @Query(value = "SELECT EXISTS(SELECT A FROM Activity A WHERE A.id = :id)")
    boolean existsById(@Param("id") long id);

    @Query(
            "SELECT A FROM Activity A WHERE " +
                    "(coalesce(:date, '') = '' OR A.date = :date) AND " +
                    "(coalesce(:type, '') = '' OR A.type LIKE %:type%) AND " +
                    "(coalesce(:subject, '') = '' OR A.subject LIKE %:subject%) AND " +
                    "(coalesce(:note, '') = '' OR A.note LIKE %:note%)"
    )
    List<Activity> searchActivities(
            @Param("date") LocalDate date,
            @Param("type") String type,
            @Param("subject") String subject,
            @Param("note") String note
    );

    @Query(
            "SELECT A FROM Activity A WHERE A.type LIKE %:value% OR A.subject LIKE %:value% OR A.note LIKE %:value%"
    )
    List<Activity> searchActivitiesByValue(
            @Param("value") String value
    );

}
