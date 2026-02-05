package org.example;
import java.util.List;

public class FlightService {
    private final org.example.FlightRepositoryImpl flightRepository = new org.example.FlightRepositoryImpl();

    public List<org.example.Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public void addOrUpdateFlight(org.example.Flight flight) {
        if (flight.getCapacity() < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        flightRepository.save(flight);
    }

    public void removeFlight(String flightNumber) {
        flightRepository.deleteById(flightNumber);
    }
}