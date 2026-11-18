package model;

import java.util.*;

public class Airport {

    private String name;
    private List<Terminal> terminals = new ArrayList<>();
    private List<Passenger> passengers = new ArrayList<>();

    public Airport(String name) {
        this.setName(name);
    }

    public void addTerminal(Terminal t) { terminals.add(t); }

    public void enter(Passenger p) {
        passengers.add(p);
    }

    public void exit(Passenger p) {
        passengers.remove(p);
    }

    // Iterator Pattern
    public Enumeration<Terminal> terminals() {
        return Collections.enumeration(terminals);
    }

    public Enumeration<Passenger> passengers() {
        return Collections.enumeration(passengers);
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
