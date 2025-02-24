package com.ads.crm.repository;

import com.ads.crm.model.address.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {


    @Query(value = "SELECT A FROM Address A WHERE A.adress = :address AND A.city = :city AND A.state = :state AND A.country = :country AND A.zipCode = :zipCode")
    Optional<Address> fetchAddress(
            final String address,
            final String city,
            final String state,
            final String country,
            final String zipCode
    );

}
