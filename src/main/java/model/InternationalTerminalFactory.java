package model;

public class InternationalTerminalFactory extends AbstractTerminalFactory {

    private static InternationalTerminalFactory instance;

    private InternationalTerminalFactory() {}

    public static synchronized InternationalTerminalFactory getInstance() {
        if (instance == null) instance = new InternationalTerminalFactory();
        return instance;
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new InternationalTerminal(name, id);
    }
}
