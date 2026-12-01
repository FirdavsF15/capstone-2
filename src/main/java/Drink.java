import java.util.ArrayList;

public class Drink implements MenuItem{

    private DrinkSize size;
    private String flavor;

    @Override
    public double calculatePrice() {
        return 0;
    }

    @Override
    public String displayDetails() {
        return "";
    }
}
