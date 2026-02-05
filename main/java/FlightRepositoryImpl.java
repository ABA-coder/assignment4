package org.example;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FlightRepositoryImpl implements org.example.CrudRepository<org.example.Flight, String> {
    private final org.example.DatabaseService db = org.example.DatabaseService.getInstance();

    @Override
    public void save(org.example.Flight flight) {
        String sql = "INSERT INTO flights (flight_number, destination, capacity) VALUES (?, ?, ?) " +
                "ON CONFLICT (flight_number) DO UPDATE SET destination = EXCLUDED.destination, capacity = EXCLUDED.capacity";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, flight.getFlightNumber());
            pstmt.setString(2, flight.getDestination());
            pstmt.setInt(3, flight.getCapacity());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<org.example.Flight> findAll() {
        List<org.example.Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights";
        try (Connection conn = db.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                flights.add(new org.example.Flight(
                        rs.getString("flight_number"),
                        rs.getString("destination"),
                        rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }

    @Override
    public Optional<org.example.Flight> findById(String id) {
        String sql = "SELECT * FROM flights WHERE flight_number = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new org.example.Flight(
                            rs.getString("flight_number"),
                            rs.getString("destination"),
                            rs.getInt("capacity")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public void deleteById(String id) {
        String sql = "DELETE FROM flights WHERE flight_number = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}