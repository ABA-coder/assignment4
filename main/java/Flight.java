package org.example;
import java.util.Objects;

public class Flight {
    private String flightNumber;
    private String destination;
    private int capacity;

    public Flight(String flightNumber, String destination, int capacity) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.capacity = capacity;
    }

    // Геттеры
    public String getFlightNumber() { return flightNumber; }
    public String getDestination() { return destination; }
    public int getCapacity() { return capacity; }

    // Сеттеры (нужны для обновления данных через API)
    public void setDestination(String destination) { this.destination = destination; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    /**
     * Уменьшает количество свободных мест при бронировании.
     * @return true, если место успешно забронировано
     */
    public boolean reserveSeat() {
        if (capacity > 0) {
            this.capacity--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Flight %s to %s (Seats left: %d)",
                flightNumber, destination, capacity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        // Рейс уникален по его номеру (flightNumber)
        return Objects.equals(flightNumber, flight.flightNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flightNumber);
    }
}