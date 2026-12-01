import java.util.ArrayList;

public class Drink implements MenuItem{

    private ArrayList<Topping> toppings;

    @Override
    public double calculatePrice() {
        return 0;
    }

    @Override
    public String displayDetails() {
        return "";
    }
}
