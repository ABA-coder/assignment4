package org.example;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PassengerRepositoryImpl implements org.example.CrudRepository<org.example.Passenger, String> {
    private final org.example.DatabaseService db = org.example.DatabaseService.getInstance();

    @Override
    public void save(org.example.Passenger passenger) {
        String sql = "INSERT INTO passengers (passport_number, name, surname, flight_number) VALUES (?, ?, ?, ?) " +
                "ON CONFLICT (passport_number) DO UPDATE SET name = EXCLUDED.name, " +
                "surname = EXCLUDED.surname, flight_number = EXCLUDED.flight_number";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, passenger.getPassportNumber());
            pstmt.setString(2, passenger.getName());
            pstmt.setString(3, passenger.getSurname());
            pstmt.setString(4, passenger.getFlightNumber());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<org.example.Passenger> findAll() {
        List<org.example.Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        try (Connection conn = db.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                passengers.add(new org.example.Passenger(
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("passport_number"),
                        rs.getString("flight_number")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passengers;
    }

    @Override
    public Optional<org.example.Passenger> findById(String id) {
        String sql = "SELECT * FROM passengers WHERE passport_number = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new org.example.Passenger(
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("passport_number"),
                            rs.getString("flight_number")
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
        String sql = "DELETE FROM passengers WHERE passport_number = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}