public class Tea extends Drink {
    public Tea() {
        super("Tea", "hot", false);
    }

    @Override
    public String serve() {
        return "Serving " + name + " (" + temperature + ", non-carbonated).";
    }
}