package com.mohamedrabiile;

import com.mohamedrabiile.booking.CarBooking;
import com.mohamedrabiile.booking.CarBookingService;
import com.mohamedrabiile.car.Car;
import com.mohamedrabiile.car.CarService;
import com.mohamedrabiile.user.User;
import com.mohamedrabiile.user.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        CarService carService = new CarService();
        CarBookingService carBookingService = new CarBookingService();
        System.out.println("CAR BOOKING SYSTEM CLI");
        System.out.println("===================");

        boolean running = true;

        while (running) {
            System.out.println("1. Book a Car");
            System.out.println("2. Delete Booking");
            System.out.println("3. View all users Booked");
            System.out.println("4. View all bookings");
            System.out.println("5. View available cars");
            System.out.println("6. View all available electric cars ");
            System.out.println("7. View all users");
            System.out.println("8. Exit");

            System.out.println("\nSelect an option");
            String option = scanner.nextLine();

            switch (option) {
                case "1" -> {
                    try {
                        // Step1 display registered users
                        System.out.println("\n Registered Users");
                        User[] users = userService.getUsers();
                        for (User user : users) {
                            System.out.println(user);
                        }
                        // Ask the user id
                        System.out.println("\n Enter User ID: ");
                        UUID userId = UUID.fromString(scanner.nextLine());
                        // display available user
                        System.out.println("\n All available cars");
                        Car[] cars = carBookingService.getAvailableCars();
                        if (cars.length == 0) {
                            System.out.println("No car are available");
                            break;
                        }
                        for (Car car : cars) {
                            System.out.println(car);
                        }
                        // ask Car ID;
                        System.out.println("Enter car id");
                        UUID carId = UUID.fromString(scanner.nextLine());

                        // ask for start date
                        System.out.println("Enter Start Date (YYYY-MM-DD)");
                        LocalDate startDate = LocalDate.parse(scanner.nextLine());

                        System.out.println("Enter end date (YYYY-MM-DD)");
                        LocalDate endDate = LocalDate.parse(scanner.nextLine());

                        // call the booking services
                        CarBooking booking = carBookingService.bookCar(userId, carId, startDate, endDate);
                        // Display booking confirmation
                        System.out.println("Booking Successfully");
                        System.out.println("Booking ID: " + booking.getId());
                        System.out.println("User: " + booking.getUser().getName());
                        System.out.println("Car: " + booking.getCar().getBrand());
                        System.out.println("Start Date : " + booking.getStartDate());
                        System.out.println("End Date : " + booking.getEndDate());
                        System.out.println("Total Price : " + booking.getPrice());
                        System.out.println("Status : " + booking.getStatus());
                        System.out.println();
                        System.out.println("Explore other options");

                    } catch (IllegalArgumentException | DateTimeParseException e) {
                        System.out.println("Booking failed  " + e.getMessage());
                    }

                }

                case "2" -> {
                    try {
                        System.out.println("Enter Book ID to cancel");
                        String bookingIdStr = scanner.nextLine();
                        UUID bookingId = UUID.fromString(bookingIdStr);
                        carBookingService.cancelBooking(bookingId);
                        System.out.println("Booking successfully canceled");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }


                case "3" -> {
                    System.out.println("Enter User ID");

//                   String userIdStr = scanner.nextLine();
                    UUID userId = UUID.fromString(scanner.nextLine());
                    CarBooking[] userBookings = carBookingService.getBookingByUserId(userId);
                    if (userBookings.length == 0) {
                        System.out.println("This user has no bookings");
                    }
//                   System.out.println("Bookings found: " + userBookings.length );
                    else {
                        for (CarBooking booking : userBookings) {
                            System.out.println(booking);
                        }
                        System.out.println();
                    }
                }
                case "4" -> {
                    CarBooking[] bookings = carBookingService.getAllBookings();
                    if (bookings.length == 0) {
                        System.out.println("No bookings found.");
                    } else {
                        for (CarBooking booking : bookings) {
                            System.out.println("Booking ID: " + booking.getId());
                            System.out.println("User: " + booking.getUser().getName());
                            System.out.println("Car: " + booking.getCar().getBrand());
                            System.out.println("Start Date: " + booking.getStartDate());
                            System.out.println("End date: " + booking.getEndDate());
                            System.out.println("Total Price " + booking.getPrice());
                            System.out.println("Status " + booking.getStatus());
                        }
                        System.out.println();
                    }
                }
                case "5" -> {
                    Car[] availableCars = carBookingService.getAvailableCars();
                    if (availableCars.length == 0) {
                        System.out.println("No avialble cars");
                    } else {
                        for (Car car : availableCars) {
//                        System.out.println(car);
                            System.out.println("Brand: " + car.getBrand());
                            System.out.println("Registration: " + car.getRegNumber());
                            System.out.println("Price per day: " + car.getRentalPricePerDay());
                            System.out.println("Car ID: " + car.getId());
                            System.out.println("--------------------");

                        }
                    }
                }
                case "6" -> {
                    Car[] isEelctric = carBookingService.getAvaialbeElectricCars();
                    if (isEelctric.length == 0) {
                        System.out.println("No Eelctric Cars");
                    } else {
                        for (Car car : isEelctric) {
                            System.out.println(car);
                            System.out.println("-----------------");
                        }
                    }
                }
                case "7" -> {
                    User[] users = userService.getUsers();
                    if (users.length == 0) {
                        System.out.println("No user is registered found.");
                    } else {
                        for (User user : users) {
                            System.out.println(user);
                        }
                        System.out.println();
                    }
                }
                case "8" -> {
                    System.out.println("\nThank you for using the car system");
                    running = false;
                }

                default -> {
                    System.out.println("Invalid option please try again");
                }

            }
        }

        scanner.close();

    }
}

