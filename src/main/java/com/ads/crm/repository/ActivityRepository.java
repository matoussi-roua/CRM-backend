package com.ads.crm.repository;

import com.ads.crm.model.activity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    @Transactional
    @Modifying
    @Query(value = "DELETE FROM Activity A WHERE A.id = :id")
    void deleteActivityById(@Param("id") long id);

    @Query(value = "SELECT EXISTS(SELECT A FROM Activity A WHERE A.id = :id)")
    boolean existsById(@Param("id") Long id);
}
