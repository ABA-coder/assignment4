package org.example;
import java.util.Objects;
import java.util.UUID;

public class Booking {
    private String bookingId;
    private org.example.Passenger passenger;
    private org.example.Flight flight;
    private String status;

    public Booking(org.example.Passenger passenger, org.example.Flight flight) {
        this.bookingId = UUID.randomUUID().toString().substring(0, 8); // Генерируем короткий ID
        this.passenger = passenger;
        this.flight = flight;

        if (flight.reserveSeat()) {
            this.status = "CONFIRMED";
        } else {
            this.status = "FAILED - NO SEATS";
        }
    }

    public void displayBooking() {
        System.out.println("----------------------");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger: " + passenger.getName() + " " + passenger.getSurname());
        System.out.println("Flight: " + flight.getFlightNumber() + " to " + flight.getDestination());
        System.out.println("Status: " + status);
        System.out.println("----------------------");
    }

    public String getBookingId() { return bookingId; }
    public String getStatus() { return status; }
    public org.example.Passenger getPassenger() { return passenger; }
    public org.example.Flight getFlight() { return flight; }
}