package model;

public class CargoTerminalFactory extends AbstractTerminalFactory {

    private static CargoTerminalFactory instance;

    private CargoTerminalFactory() {}

    public static synchronized CargoTerminalFactory getInstance() {
        if (instance == null) instance = new CargoTerminalFactory();
        return instance;
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new CargoTerminal(name, id);
    }
}
