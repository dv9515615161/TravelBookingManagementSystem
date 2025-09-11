package com.nt.travel.travelbookingmanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.nt.repository")
@ComponentScan(basePackages = "com.nt")
@EntityScan(basePackages = "com.nt.entity")
public class TravelBookingManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(TravelBookingManagementSystemApplication.class, args);
    }

}
