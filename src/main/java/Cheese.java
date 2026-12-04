import enums.CheeseType;
import enums.MealType;

public class Cheese implements Topping{

    private boolean extra;
    private CheeseType cheeseType;

    public Cheese(CheeseType cheeseType){
        this.extra =false;
        this.cheeseType = cheeseType;
    }

    public CheeseType getCheeseType() {
        return cheeseType;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public double calculateExtraCost(MealType mealType) {
        double cost=0;

        //this method takes in the size of the meal the cheese topping is in and changes the price accordingly
        switch(mealType){
            case SINGLE ->{
                cost = .75;
                if(this.extra){
                    cost+=.30;
                }
                break;
            }
            case THREE_TACO -> {
                cost = 1.50;
                if(this.extra){
                    cost+=.6;
                }
                break;
            }
            case BURRITO ->{
                cost = 2.25;
                if(this.extra){
                    cost+=.90;
                }
                break;
            }
        }
        return cost;
    }
}
