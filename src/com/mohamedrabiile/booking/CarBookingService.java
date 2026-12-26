package com.mohamedrabiile.booking;

import com.mohamedrabiile.car.Car;
import com.mohamedrabiile.car.CarDao;
import com.mohamedrabiile.user.User;
import com.mohamedrabiile.user.UserDao;
import com.mohamedrabiile.user.UserService;
import com.mohamedrabiile.car.CarService;
import com.mohamedrabiile.booking.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.UUID;
import java.time.LocalDate;

import static com.mohamedrabiile.car.CarDao.findCarById;
import static com.mohamedrabiile.user.UserDao.findUserById;


public class CarBookingService {
    private final UserService userService = new UserService();
    private final CarService carService = new CarService();

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {
        // 1. Look up the user by userId;
        User user = userService.findUserById(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found ");
        }

        // 2. Look up the car by carId
        Car car = carService.findCarById(carId);
        if (car == null) {
            throw new IllegalArgumentException("Car id can not be a null");
        } if(findCarById(carId) == null)
            throw new IllegalArgumentException("User not found");

        // 3. Validate the dates:
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date can not be in the past");

        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date");

        }
        // 4. get all the current bookings
        CarBooking[] bookings = CarBookingDao.getBookings();
        // 5. Check whether an active booking already holds this car
        for (CarBooking booking : bookings) {
            if (booking.getCar().getId().equals(carId) && booking.getStatus() == BookingStatus.ACTIVE) {
                throw new IllegalArgumentException("Car is not available");

            }

        }
        // 6. Calculate the number of rental days
        long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate) == 0 ? 1 : ChronoUnit.DAYS.between(startDate, endDate);

        // 7. Calculate the price
        BigDecimal Totalprice = car.getRentalPricePerDay().multiply(BigDecimal.valueOf(numberOfDays));

        // 8. Build car booking with a UUID, user, car dates, price BookingStatus.Actie and booked at

        CarBooking booking = new CarBooking(user, car, startDate, endDate, Totalprice, BookingStatus.ACTIVE, LocalDateTime.now());

        // 9. Save the booking through the DAO
        CarBookingDao.addBooking(booking);

        return booking;

    }

    public void cancelBooking(UUID bookingId) {
        CarBooking booking = CarBookingDao.findBookingById(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("booking not found");
        }
        if (booking.getStatus() != BookingStatus.ACTIVE) {
            throw new IllegalArgumentException("Only active bookings can be cancelled");
        }
        booking.setStatus(BookingStatus.CANCELLED);
//        System.out.println("Booking successfully canceled");
    }

    // add a method for view all users booked
    public CarBooking[] getBookingByUserId(UUID userId) {
        CarBooking[] bookings = CarBookingDao.getBookings();
        CarBooking[] userBookings = new CarBooking[bookings.length];
        int count = 0;
        for (CarBooking booking : bookings) {
            if (booking.getUser().getId().equals(userId)) {
                userBookings[count] = booking;
                count++;
            }
        }
        return Arrays.copyOf(userBookings, count);
    }

    // retrieve all bookings
    public CarBooking[] getAllBookings() {
        return CarBookingDao.getBookings();
    }

    // retrieve all users
    public User[] getAllUsers() {
        return UserDao.getUsers();
    }

    // all  electric cars
    public Car[] getAvaialbeElectricCars() {
        Car[] cars = getAvailableCars();
        Car[] electricCars = new Car[cars.length];
        int count = 0;
        for (Car car : cars) {
            if (car.isElectric()) {
                electricCars[count] = car;
                count++;
            }

        }
        return Arrays.copyOf(electricCars, count);
    }

    // retrieve all available booking cars
    public Car[] getAvailableCars() {
        Car[] cars = carService.getCars();
        CarBooking[] bookings = CarBookingDao.getBookings();
        Car[] availableCars = new Car[cars.length];
        int count = 0;
        for (Car car : cars) {
            boolean isAvailable = true;
            for (CarBooking booking : bookings) {
                if (booking.getCar().getId().equals(car.getId()) && booking.getStatus() == BookingStatus.ACTIVE) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) {

                availableCars[count] = car;
                count++;
            }

        }
        return Arrays.copyOf(availableCars, count);
    }


}
