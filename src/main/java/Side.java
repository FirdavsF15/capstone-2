import enums.MealType;
import enums.SideType;

public class Side implements Topping{

    private SideType sideType;

    public Side(SideType sideType) {
        this.sideType = sideType;
    }

    public SideType getSideType() {
        return sideType;
    }

    public void setSideType(SideType sideType) {
        this.sideType = sideType;
    }

    @Override
    public double calculateExtraCost(MealType mealType) {
        return 0;
    }
}
