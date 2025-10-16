public class DrinkMachine {
    public static void main(String[] args) {
        DrinkFactory factory = new SodaFactory();
        Drink drink = factory.createDrink();
        System.out.println(drink.serve());

        factory = new TeaFactory();
        drink = factory.createDrink();
        System.out.println(drink.serve());
    }
}
