package org.example;
public class FlightDTO {
    private String number;
    private String destination;
    private int capacity;

    public String getNumber() { return number; }
    public String getDestination() { return destination; }
    public int getCapacity() { return capacity; }

    public void setNumber(String number) { this.number = number; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
}