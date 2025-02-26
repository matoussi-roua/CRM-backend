package com.ads.crm.repository;

import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.contact.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

//    @Query(
//            "SELECT C FROM Contact C WHERE " +
//                    "(coalesce(LOWER(:firstName), '') = '' OR LOWER(C.firstName) LIKE CONCAT('%', LOWER(:firstName), '%')) AND " +
//                    "(coalesce(LOWER(:lastName), '') = '' OR LOWER(C.lastName) LIKE CONCAT('%', LOWER(:lastName), '%')) AND " +
//                    "(coalesce(LOWER(:email), '') = '' OR LOWER(C.email) LIKE CONCAT('%', LOWER(:email), '%')) AND " +
//                    "(coalesce(LOWER(:phone), '') = '' OR LOWER(C.phone) LIKE CONCAT('%', LOWER(:phone), '%')) AND " +
//                    "(coalesce(LOWER(:company), '') = '' OR LOWER(C.company) LIKE CONCAT('%', LOWER(:company), '%')) AND " +
//                    "(coalesce(LOWER(:jobTitle), '') = '' OR LOWER(C.jobTitle) LIKE CONCAT('%', LOWER(:jobTitle), '%')) AND " +
//                    "(coalesce(LOWER(:contactOwnerEmail), '') = '' OR LOWER(C.contactOwner.email) LIKE CONCAT('%', LOWER(:contactOwnerEmail), '%'))"
//    )
@Query(
        "SELECT c FROM Contact c WHERE " +
                "(coalesce(:firstName, '') = '' OR c.firstName LIKE %:firstName%) AND " +
                "(coalesce(:lastName, '') = '' OR c.lastName LIKE %:lastName%) AND " +
                "(coalesce(:email, '') = '' OR c.email LIKE %:email%) AND " +
                "(coalesce(:phone, '') = '' OR c.phone LIKE %:phone%) AND " +
                "(coalesce(:company, '') = '' OR c.company LIKE %:company%) AND " +
                "(coalesce(:jobTitle, '') = '' OR c.jobTitle LIKE %:jobTitle%)"
)
List<Contact> searchContacts(
        @Param("firstName") String firstName,
        @Param("lastName") String lastName,
        @Param("email") String email,
        @Param("phone") String phone,
        @Param("company") String company,
        @Param("jobTitle") String jobTitle
);



    @Query(value = "SELECT C FROM Contact C WHERE C.id =:id ")
    Optional<Contact> fetchById(@Param("id") final Long id);

    @Query(value = "SELECT C FROM Contact C WHERE C.email = :email")
    Optional<Contact> fetchByEmail(@Param("email") final String email);

    @Query("SELECT CASE WHEN COUNT(C) > 0 THEN true ELSE false END FROM Contact C WHERE C.email = :email")
    boolean existsByEmail(@Param("email") String email);

    @Modifying
    @Transactional
    @Query("DELETE  FROM Contact C WHERE C.email =:email")
    void deleteByEmail(@Param("email") final String email);

    @Query(
            "SELECT A FROM Contact A WHERE A.firstName LIKE %:value% OR A.lastName LIKE %:value% OR A.email LIKE %:value% OR A.company LIKE %:value% OR A.jobTitle LIKE %:value% OR A.phone LIKE %:value%"
    )
    List<Contact> searchContactsByValue(@Param("value") String value);

}
