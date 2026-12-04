import enums.MealType;

public abstract interface Topping {

    public double calculateExtraCost(MealType mealType);
}
