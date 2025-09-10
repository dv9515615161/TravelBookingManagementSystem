package com.nt.travel.travelbookingmanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages ="com.nt")
public class TravelBookingManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(TravelBookingManagementSystemApplication.class, args);
    }

}
