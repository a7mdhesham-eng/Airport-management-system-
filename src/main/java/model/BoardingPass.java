package model;

public class BoardingPass {

    private int boardingPassId;
    private int passengerId;
    private int flightId;
    private int terminalId;
    private double totalPrice;
    
    public BoardingPass() {}
	public BoardingPass( int passengerId, int flightId, int terminalId, double totalPrice) {
	
		this.passengerId = passengerId;
		this.flightId = flightId;
		this.terminalId = terminalId;
		this.totalPrice = totalPrice;
	}
	public BoardingPass(int boardingPassId, int passengerId, int flightId, int terminalId, double totalPrice) {
		this.boardingPassId = boardingPassId;
		this.passengerId = passengerId;
		this.flightId = flightId;
		this.terminalId = terminalId;
		this.totalPrice = totalPrice;
	}
	public int getBoardingPassId() {
		return boardingPassId;
	}
	public void setBoardingPassId(int boardingPassId) {
		this.boardingPassId = boardingPassId;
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
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

    // getters and setters...
}
