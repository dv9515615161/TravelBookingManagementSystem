package com.nt.Runner;

import com.nt.entity.Travel;
import com.nt.service.ITravelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class StartupRunner implements CommandLineRunner {

    @Autowired
    private ITravelService travelService;
    Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) throws Exception {
        System.out.println("======= Welcome TO Travel Booking Management System =======");

        while (true) {
            displayOptions();
            int choice = getIntInput("Enter The choice:");
            switch (choice) {
                case 1:
                    addNewTravel();
                    break;

                case 2:
                    retrieveAllBookings();
                    break;
                case 3:
                    findTravelById("Enter the Travel Id:");
                    break;

                case 4:
                    deleteBookingById("Enter the Travel Id:");


            }
        }


    }

    private void deleteBookingById(String message) {

        Long id = getLongInput(message);

    }


    private void displayOptions() {
        System.out.println("Main Menu");
        System.out.println("1.Add a New Travel Booking.");
        System.out.println("2.Retrieve All Travel Bookings.");
        System.out.println("3.Find a Travel Booking By ID.");
        System.out.println("4.Delete a Travel Booking By ID.");
        System.out.println("5.Check If a Travel Booking Exists.");
        System.out.println("6.Count Total Travel Bookings.");
        System.out.println("7.Delete a Specific Travel Booking.");
        System.out.println("8.Delete All Travel Bookings.");
        System.out.println("9.Exit.");

    }

    private void addNewTravel() {
        System.out.println("\n===== Add Travel ====== ");
        System.out.println("Enter Destination:");
        String destination = scanner.nextLine();
        System.out.println("Enter Mode of Transport (Bus/Train/Flight/car):");
        String transportationMode = scanner.nextLine();
        Double price = getDoubleInput("Enter Price:");
        Travel travel = new Travel();
        travel.setDestination(destination);
        travel.setTransportationMode(transportationMode);
        travel.setPrice(price);
        try {
            travelService.addTravel(travel);
            System.out.println("Travel Added Successfully");
        } catch (Exception e) {
            System.out.println("Error Adding the travel" + e.getMessage());
        }

    }

    private void retrieveAllBookings() {
        System.out.println("\n===== All Bookings ======");
        Iterable<Travel> travels = travelService.getAllTravels();
        System.out.printf("%-5s %-20s %-20s %-20s%n", "ID", "Destination", "TransportationMode", "Price");
        boolean has = false;
        for (Travel travel : travels) {
            has = true;
            System.out.printf("%-5s %-20s %-20s %-9.2f%n", travel.getId(), travel.getDestination(), travel.getTransportationMode(), travel.getPrice());
        }
        if (!has) {
            System.out.println("No Travels Found");
        }

    }

    private void findTravelById(String message) {

        System.out.println("\n==== Find Travel By id ==== ");
        Long travelId = getLongInput(message);
        Optional<Travel> travelopt = travelService.getTravelById(travelId);
        if (travelopt.isPresent()) {
            Travel travel = travelopt.get();
            System.out.println("\n==== Travel Details ===");
            System.out.println("Travel Id: " + travel.getId());
            System.out.println("Destination:" + travel.getDestination());
            System.out.println("Mode Of Transport:" + travel.getTransportationMode());
            System.out.println("Price:" + travel.getPrice());
        } else System.out.println("Travel bookings on id " + travelId + " are Found");
    }


    //Helper Methods to validate inputs
    private int getIntInput(String message) {
        while (true) {
            try {
                System.out.println(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }

    }

    private Double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.println(message);
                return Double.parseDouble(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }

        }
    }

    private Long getLongInput(String message) {
        while (true) {
            try {
                System.out.println(message);
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

}
