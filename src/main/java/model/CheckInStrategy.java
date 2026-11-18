package model;

public interface CheckInStrategy {
    double calculatePrice(Flight f, Passenger p);
}
