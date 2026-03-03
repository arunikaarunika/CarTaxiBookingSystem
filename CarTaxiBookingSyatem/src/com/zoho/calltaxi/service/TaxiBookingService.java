package com.zoho.calltaxi.service;

import com.zoho.calltaxi.model.Taxi;
import com.zoho.calltaxi.model.Booking;

import java.util.ArrayList;
import java.util.List;

public class TaxiBookingService {

    private List<Taxi> taxis = new ArrayList<>();
    private int bookingIdCounter = 1;

    public TaxiBookingService(int taxiCount) {
        for (int i = 1; i <= taxiCount; i++) {
            taxis.add(new Taxi(i));
        }
    }

    public void bookTaxi(int customerId, char from, char to, int pickupTime) {

        Taxi allocatedTaxi = null;
        int minimumDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {

            if (taxi.getFreeTime() <= pickupTime) {

                int distance = Math.abs(taxi.getCurrentPoint() - from);

                if (allocatedTaxi == null ||
                        distance < minimumDistance ||
                        (distance == minimumDistance &&
                                taxi.getTotalEarnings() < allocatedTaxi.getTotalEarnings())) {

                    allocatedTaxi = taxi;
                    minimumDistance = distance;
                }
            }
        }

        if (allocatedTaxi == null) {
            System.out.println("No Taxi Available. Booking Rejected.");
            return;
        }

        int distanceInKm = Math.abs(to - from) * 15;
        int travelTime = Math.abs(to - from); // 1 hour per point
        int dropTime = pickupTime + travelTime;
        int amount = calculateFare(distanceInKm);

        Booking booking = new Booking(
                bookingIdCounter++,
                customerId,
                from,
                to,
                pickupTime,
                dropTime,
                amount
        );

        allocatedTaxi.getBookings().add(booking);
        allocatedTaxi.setCurrentPoint(to);
        allocatedTaxi.setFreeTime(dropTime);
        allocatedTaxi.addEarnings(amount);

        System.out.println("Taxi-" + allocatedTaxi.getTaxiId() + " is allotted.");
    }

    private int calculateFare(int distance) {
        if (distance <= 5) {
            return 100;
        }
        return 100 + (distance - 5) * 10;
    }

    public void displayTaxiDetails() {

        for (Taxi taxi : taxis) {

            System.out.println("\nTaxi-" + taxi.getTaxiId() +
                    " Total Earnings: Rs. " + taxi.getTotalEarnings());

            System.out.println("BookingID CustomerID From To PickupTime DropTime Amount");

            for (Booking booking : taxi.getBookings()) {

                System.out.println(
                        booking.getBookingId() + "          " +
                        booking.getCustomerId() + "         " +
                        booking.getFromPoint() + "    " +
                        booking.getToPoint() + "    " +
                        booking.getPickupTime() + "        " +
                        booking.getDropTime() + "        " +
                        booking.getAmount()
                );
            }
        }
    }
}