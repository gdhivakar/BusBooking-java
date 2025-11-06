package BusResv;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Booking {
    String passengerName;
    int age;
    String gender;
    int busNo;
    Date date;

    Booking(Scanner sc) {
        System.out.print("Enter passenger name: ");
        passengerName = sc.nextLine();

        System.out.print("Enter age: ");
        age = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter gender: ");
        gender = sc.nextLine();

        System.out.print("Enter bus number: ");
        busNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter date (dd-MM-yyyy): ");
        String dateInput = sc.nextLine();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format. Please use dd-MM-yyyy");
        }
    }

    public boolean isAvailable(ArrayList<Booking> bookings, ArrayList<BusDetails> buses) {
        int capacity = 0;
        for (BusDetails b : buses) {
            if (b.getBusNo() == busNo)
                capacity = b.getCapacity();
        }

        int booked = 0;
        for (Booking b : bookings) {
            if (b.busNo == busNo && b.date.equals(date)) {
                booked++;
            }
        }

        return booked < capacity;
    }
}
