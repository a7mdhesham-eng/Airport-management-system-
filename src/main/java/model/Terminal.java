package model;

public abstract class Terminal {

    protected int terminalId;
    protected String name;

    public Terminal(String name, int terminalId) {
        this.name = name;
        this.terminalId = terminalId;
    }

    public int getTerminalId() { return terminalId; }
    public String getName() { return name; }
}
