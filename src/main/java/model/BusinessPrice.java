package model;

public class BusinessPrice implements CheckInStrategy {
    public double calculatePrice(Flight f, Passenger p) {
        return 220.0;
    }
}
