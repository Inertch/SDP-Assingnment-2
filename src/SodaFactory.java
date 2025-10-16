public class SodaFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Soda();
    }
}


