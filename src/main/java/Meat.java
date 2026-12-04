import enums.MealType;
import enums.MeatType;

public class Meat implements Topping{

    private boolean extra;
    private MeatType meat;

    public Meat(MeatType meat) {
        this.extra = false;
        this.meat = meat;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public MeatType getMeat() {
        return meat;
    }

    public void setMeat(MeatType meat) {
        this.meat = meat;
    }

    @Override
    public double calculateExtraCost(MealType mealType) {
        double cost=0;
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
