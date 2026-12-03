import enums.MealType;
import enums.ShellType;

import java.util.ArrayList;

public class Taco implements MenuItem{

    private ArrayList<Topping> toppings;
    private double price;
    private MealType meal;
    private ShellType shell;

    public Taco(ArrayList<Topping> toppings, double price, MealType meal, ShellType shell) {
        this.toppings = new ArrayList<>();
        this.price = price;
        this.meal = meal;
        this.shell = shell;
    }

    public void addTopping(){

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
