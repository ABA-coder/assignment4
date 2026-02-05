package org.example;
import com.google.gson.Gson;
import java.util.List;

public class FlightController {
    private final org.example.FlightService flightService = new org.example.FlightService();
    private final Gson gson = new Gson();

    public String getAllFlights() {
        List<org.example.Flight> flights = flightService.getAllFlights();
        return gson.toJson(flights);
    }

    public void addFlight(String jsonBody) {
        org.example.FlightDTO dto = gson.fromJson(jsonBody, org.example.FlightDTO.class);
        org.example.Flight flight = new org.example.Flight(dto.getNumber(), dto.getDestination(), dto.getCapacity());
        flightService.addOrUpdateFlight(flight);
    }

    public void deleteFlight(String flightNumber) {
        flightService.removeFlight(flightNumber);
    }
}