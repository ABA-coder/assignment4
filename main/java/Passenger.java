package org.example;
import java.util.Objects;

public class Passenger extends Human {
    private String passportNumber;
    private String flightNumber;

    public Passenger(String name, String surname, String passportNumber, String flightNumber) {
        super(name, surname);
        this.passportNumber = passportNumber;
        this.flightNumber = flightNumber;
    }

    public String getPassportNumber() { return passportNumber; }
    public String getFlightNumber() { return flightNumber; }

    @Override
    public String getRole() {
        return "Passenger";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Passenger)) return false;
        if (!super.equals(o)) return false; // Важно: проверяем name и surname
        Passenger p = (Passenger) o;
        return Objects.equals(passportNumber, p.passportNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), passportNumber);
    }
}