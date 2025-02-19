package com.ads.crm;

import com.ads.crm.model.role.Role;
import com.ads.crm.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class CrmApplication {

    private final RoleRepository roleRepository;

    public static void main(String[] args) {
        SpringApplication.run(CrmApplication.class, args);
    }



    @PostConstruct
    public void init() {
        roleRepository.save(new Role("USER"));
    }
}
