public abstract class Drink {
    protected String name;
    protected String temperature;
    protected boolean isCarbonated;

    public Drink(String name, String temperature, boolean isCarbonated) {
        this.name = name;
        this.temperature = temperature;
        this.isCarbonated = isCarbonated;
    }

    public abstract String serve();
}
