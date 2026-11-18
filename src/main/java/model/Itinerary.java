package model;

import java.util.*;

public class Itinerary {

    private List<Flight> flights = new ArrayList<>();

    public void addFlight(Flight f) {
        flights.add(f);
    }

    public void removeFlight(int flightId) {
        flights.removeIf(f -> f.getFlightId() == flightId);
    }

    public List<Flight> getFlights() { 
        return flights; 
    }

    // REQUIRED by Passenger.hasFlight()
    public boolean containsFlight(int flightId) {
        return flights.stream()
                      .anyMatch(f -> f.getFlightId() == flightId);
    }

    // Iterator Pattern (Enumeration)
    public Enumeration<Flight> flights() {
        return Collections.enumeration(flights);
    }
}
