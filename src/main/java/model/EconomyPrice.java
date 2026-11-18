package model;

public class EconomyPrice implements CheckInStrategy {
    public double calculatePrice(Flight f, Passenger p) {
        return 100.0;
    }
}
