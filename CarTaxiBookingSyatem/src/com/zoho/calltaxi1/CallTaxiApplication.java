package com.zoho.calltaxi1;

import com.zoho.calltaxi.service.TaxiBookingService;
import java.util.Scanner;

public class CallTaxiApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaxiBookingService service = new TaxiBookingService(4);

        while (true) {

            System.out.println("\n--- Call Taxi Booking Application ---");
            System.out.println("1. Book Taxi");
            System.out.println("2. Display Taxi Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Customer ID: ");
                    int customerId = scanner.nextInt();

                    System.out.print("Pickup Point (A-F): ");
                    char from = scanner.next().toUpperCase().charAt(0);

                    System.out.print("Drop Point (A-F): ");
                    char to = scanner.next().toUpperCase().charAt(0);

                    System.out.print("Pickup Time (Hour): ");
                    int pickupTime = scanner.nextInt();

                    service.bookTaxi(customerId, from, to, pickupTime);
                    break;

                case 2:
                    service.displayTaxiDetails();
                    break;

                case 3:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}