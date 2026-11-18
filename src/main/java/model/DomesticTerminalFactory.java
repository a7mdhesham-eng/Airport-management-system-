package model;

public class DomesticTerminalFactory extends AbstractTerminalFactory {

    private static DomesticTerminalFactory instance;

    private DomesticTerminalFactory() {}

    public static DomesticTerminalFactory getInstance() {
        if (instance == null)
            instance = new DomesticTerminalFactory();
        return instance;
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new DomesticTerminal(name, id);
    }
}
