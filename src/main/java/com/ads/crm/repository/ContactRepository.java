package com.ads.crm.repository;

import com.ads.crm.model.contact.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    @Query(
            "SELECT C FROM Contact C WHERE " +
                    "(coalesce(LOWER(:firstName), '') = '' OR LOWER(C.firstName) LIKE CONCAT('%', LOWER(:firstName), '%')) AND " +
                    "(coalesce(LOWER(:lastName), '') = '' OR LOWER(C.email) LIKE CONCAT('%', LOWER(:email), '%')) AND " +
                    "(coalesce(LOWER(:email), '') = '' OR LOWER(C.email) LIKE CONCAT('%', LOWER(:email), '%')) AND " +
                    "(coalesce(LOWER(:phone), '') = '' OR LOWER(C.phone) LIKE CONCAT('%', LOWER(:phone), '%')) AND " +
                    "(coalesce(LOWER(:company), '') = '' OR LOWER(C.company) LIKE CONCAT('%', LOWER(:company), '%')) AND " +
                    "(coalesce(LOWER(:jobTitle), '') = '' OR LOWER(C.jobTitle) LIKE CONCAT('%', LOWER(:jobTitle), '%')) AND " +
                    "(coalesce(LOWER(:contactOwnerEmail), '') = '' OR LOWER(C.contactOwner.email) LIKE CONCAT('%', LOWER(:contactOwnerEmail), '%'))"
    )
    List<Contact> searchContacts(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("email") String email,
            @Param("phone") String phone,
            @Param("company") String company,
            @Param("jobTitle") String jobTitle,
            @Param("contactOwnerEmail") String contactOwnerEmail
    );

    @Query(value = "SELECT C FROM Contact C WHERE C.id =: id ")
    Optional<Contact> fetchById(@Param("id") final Long id);

    @Query(value = "SELECT C FROM Contact C WHERE C.email = :email")
    Optional<Contact> fetchByEmail(@Param("email") final String email);

    @Query("SELECT CASE WHEN COUNT(C) > 0 THEN true ELSE false END FROM Contact C WHERE C.email = :email")
    boolean existsByEmail(@Param("email") String email);

}
