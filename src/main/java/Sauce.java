import enums.MealType;
import enums.SauceType;

public class Sauce implements Topping{

    private SauceType sauceType;

    public Sauce(SauceType sauceType) {
        this.sauceType = sauceType;
    }

    public SauceType getSauceType() {
        return sauceType;
    }

    public void setSauceType(SauceType sauceType) {
        this.sauceType = sauceType;
    }

    @Override
    public double calculateExtraCost(MealType mealType) {
        return 0;
    }
}
