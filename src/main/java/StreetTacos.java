import enums.MealType;
import enums.MeatType;
import enums.RegularTopping;
import enums.ShellType;

import java.util.ArrayList;

public class StreetTacos extends Taco {

    public StreetTacos(ArrayList<Topping> toppings, double price, MealType meal, ShellType shell, boolean salsa, boolean queso) {
        super(toppings, price, meal, shell, salsa, queso);
    }


}
