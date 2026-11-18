package model;



public class Passenger {

    private int passengerId;
    private String name;
    private String ssn;

    private Itinerary itinerary = new Itinerary();

    public boolean hasFlight(int flightId) {
        return itinerary.containsFlight(flightId);
    }

    public String buildNotificationMessage(Flight flight, Terminal terminal) {
        return "Flight " + flight.getFlightId()
             + " updated to '" + flight.getStatus()
             + "' at Terminal " + terminal.getTerminalId();
    }


    // Getters and setters
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int id) { this.passengerId = id; }

    public String getName() { return name; }
    public void setName(String n) { this.name = n; }

    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }

    public Itinerary getItinerary() { return itinerary; }
}
