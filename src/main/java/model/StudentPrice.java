package model;

public class StudentPrice implements CheckInStrategy {
    public double calculatePrice(Flight f, Passenger p) {
        return 50.0;
    }
}
