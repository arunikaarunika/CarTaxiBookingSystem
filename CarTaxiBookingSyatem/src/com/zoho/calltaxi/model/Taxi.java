package com.zoho.calltaxi.model;

import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentPoint;
    private int freeTime;
    private int totalEarnings;
    private List<Booking> bookings;

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentPoint = 'A';
        this.freeTime = 0;
        this.totalEarnings = 0;
        this.bookings = new ArrayList<>();
    }

    public int getTaxiId() {
        return taxiId;
    }

    public char getCurrentPoint() {
        return currentPoint;
    }

    public void setCurrentPoint(char currentPoint) {
        this.currentPoint = currentPoint;
    }

    public int getFreeTime() {
        return freeTime;
    }

    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }

    public int getTotalEarnings() {
        return totalEarnings;
    }

    public void addEarnings(int amount) {
        this.totalEarnings += amount;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}