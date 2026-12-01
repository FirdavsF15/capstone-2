import java.util.ArrayList;

public class Taco implements MenuItem{

    private ArrayList<Topping> toppings;
    private double price;
    private MealType meal;
    private ShellType shell;

    public Taco(ArrayList<Topping> toppings, double price, MealType meal, ShellType shell) {
        this.toppings = toppings;
        this.price = price;
        this.meal = meal;
        this.shell = shell;
    }

    @Override
    public double calculatePrice() {
        return 0;
    }

    @Override
    public String displayDetails() {
        return "";
    }
}
