package service;

import model.*;

public class AirportFacade {

    private CheckInStrategy strategy;

    public AirportFacade(CheckInStrategy s) {
        strategy = s;
    }

    public void checkIn(Passenger p, Itinerary it) {

        BoardingPassDB bpdb = new BoardingPassDB();

        for (Flight f : it.getFlights()) {

            double price = strategy.calculatePrice(f, p);

            bpdb.insertBoardingPass(new BoardingPass(
                p.getPassengerId(),
                f.getFlightId(),
                f.getTerminalId(),
                price
            ));
        }
    }
}
