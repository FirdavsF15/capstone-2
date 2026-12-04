import enums.MealType;
import enums.MeatType;

public class Meat implements Topping{

    private boolean extra;
    private MeatType meat;

    public Meat(MeatType meat) {
        this.extra = false;
        this.meat = meat;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public MeatType getMeat() {
        return meat;
    }

    @Override
    public double calculateExtraCost(MealType mealType) {
        double cost=0;

        //this method takes in the size of the meal the meat topping is in and changes the price accordingly
        switch(mealType){
            case SINGLE ->{
                cost = 1.00;
                if(this.extra){
                    cost+=.50;
                }
                break;
            }
            case THREE_TACO -> {
                cost = 2.00;
                if(this.extra){
                    cost+=1.00;
                }
                break;
            }
            case BURRITO ->{
                cost = 3.00;
                if(this.extra){
                    cost+=1.50;
                }
                break;
            }
        }
        return cost;
    }
}
