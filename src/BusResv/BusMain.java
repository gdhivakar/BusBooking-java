package BusResv;

import java.util.*;

public class BusMain {
    public static void main(String[] args) {

        ArrayList<BusDetails> busList = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        // Initialize buses
        busList.add(new BusDetails("Gov", 1001, false, 5));
        busList.add(new BusDetails("Gov", 1002, true, 40));
        busList.add(new BusDetails("Pri", 2001, true, 70));
        busList.add(new BusDetails("Pri", 2002, true, 65));

        // Display available buses
        for (BusDetails bus : busList) {
            bus.display();
        }

        Scanner sc = new Scanner(System.in);
        int option = 1;

        while (option == 1) {
            System.out.println("\nEnter 1 to book or 2 to exit:");
            option = sc.nextInt();
            sc.nextLine(); // consume newline

            if (option == 1) {
                System.out.print("How many tickets do you want to book? ");
                int totalTickets = sc.nextInt();
                sc.nextLine();

                ArrayList<Booking> tempBookings = new ArrayList<>();

                for (int i = 1; i <= totalTickets; i++) {
                    System.out.println("\nEnter details for passenger " + i + ":");
                    Booking booking = new Booking(sc);
                    tempBookings.add(booking);
                }

                // Check availability for each booking
                boolean allAvailable = true;
                for (Booking b : tempBookings) {
                    if (!b.isAvailable(bookings, busList)) {
                        allAvailable = false;
                        System.out.println("Bus " + b.busNo + " on " + b.date + " is full!");
                        break;
                    }
                }

                if (allAvailable) {
                    bookings.addAll(tempBookings);
                    System.out.println(" All bookings confirmed!");
                } else {
                    System.out.println(" Some bookings failed due to full capacity.");
                }
            }
        }

        System.out.println("Thank you for using Bus Booking System!");
    }
}
