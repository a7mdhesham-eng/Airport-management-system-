package model;

import java.sql.Timestamp;

public class Notification {

    private int notificationId;
    private int passengerId;
    private int flightId;
    private int terminalId;
    private String message;
    private Timestamp createdAt;
    public Notification() {}
    
	public Notification(int notificationId, int passengerId, int flightId, int terminalId, String message,
			Timestamp createdAt) {
		super();
		this.notificationId = notificationId;
		this.passengerId = passengerId;
		this.flightId = flightId;
		this.terminalId = terminalId;
		this.message = message;
		this.createdAt = createdAt;
	}
	public int getNotificationId() {
		return notificationId;
	}
	public void setNotificationId(int notificationId) {
		this.notificationId = notificationId;
	}
	public int getPassengerId() {
		return passengerId;
	}
	public void setPassengerId(int passengerId) {
		this.passengerId = passengerId;
	}
	public int getFlightId() {
		return flightId;
	}
	public void setFlightId(int flightId) {
		this.flightId = flightId;
	}
	public int getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(int terminalId) {
		this.terminalId = terminalId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp timestamp) {
		this.createdAt = timestamp;
	}

    // getters and setters...
}
