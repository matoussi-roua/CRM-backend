package com.ads.crm.model.contact;

import com.ads.crm.model.activity.Activity;
import com.ads.crm.model.address.Address;
import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@Entity
@Table
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Contact {
    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "company", nullable = false)
    private String company;

    @Column(name = "job_title", nullable = false)
    private String jobTitle;

    @OneToOne
    private Contact contactOwner;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "address_id")
    private Address addressContact;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "participants_activities",
            joinColumns = @JoinColumn(name = "contact_id"),
            inverseJoinColumns = @JoinColumn(name = "activity _id"))
    private List<Activity> activitiesToAttend;

}
