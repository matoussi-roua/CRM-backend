package com.ads.crm.model.address;

import com.ads.crm.model.contact.Contact;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "adress")
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Address {
    @GeneratedValue
    @Id
    @Column(name = "id_adress")
    private Long id;
    @Column(name = "adress")
    private String adress;
    @Column(name = "city")
    private String city;
    @Column(name = "country")
    private String country;
    @Column(name = "state")
    private String state;
    @Column(name = "zip_code")
    private String zipCode;

    @OneToMany(mappedBy = "addressContact")
    private List<Contact> contactsByAddress;

}
