package com.mohamedrabiile.booking;

import java.util.UUID;

public class CarBookingDao {
    private static CarBooking[] bookings = {};
    public static CarBooking[] getBookings(){
        return bookings;
    }
    public static CarBooking findBookingById(UUID bookingId){
     for(CarBooking booking : bookings){
//         System.out.println("Searching for: " + bookingId);
//         System.out.println("Stored ID: " + booking.getId());
         if(booking.getId().equals(bookingId)){
             return booking;
         }
     }
     return null;
    }
    // add new car
    public static CarBooking addBooking(CarBooking booking){
        CarBooking[] newBookings = new CarBooking[bookings.length + 1];
        for(int i = 0; i < bookings.length; i ++){
            newBookings[i] = bookings[i];
        }
        newBookings[bookings.length] = booking;
        bookings = newBookings;
//        System.out.println("Total bookings stored: " + bookings.length);
        return booking;
    }
}
