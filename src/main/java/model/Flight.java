package model;

public class Flight {

    private int flightId;
    private String source;
    private String destination;
    private String departureTime; // DATETIME as String
    private String status;
    private int terminalId;

    public int getFlightId() { return flightId; }
    public void setFlightId(int flightId) { this.flightId = flightId; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getTerminalId() { return terminalId; }
    public void setTerminalId(int terminalId) { this.terminalId = terminalId; }
}
