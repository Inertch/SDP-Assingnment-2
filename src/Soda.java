public class Soda extends Drink {
    public Soda() {
        super("Soda", "cold", true);
    }

    @Override
    public String serve() {
        return "Serving " + name + " (" + temperature + ", carbonated).";
    }
}

