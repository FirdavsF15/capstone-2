import enums.DrinkSize;

public class Drink implements MenuItem{

    private DrinkSize size;
    private String flavor;

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    @Override
    public double calculatePrice() {

        switch(size){
            case SMALL->{return 2.00;}
            case MEDIUM->{return 2.50;}
            case LARGE->{return 3.00;}
        }
        return 0;
    }

    @Override
    public StringBuilder displayDetails() {
        StringBuilder drinkDetails = new StringBuilder();

        drinkDetails.append("\n").append(flavor).append("\t\t\t +$").append(calculatePrice());

        return drinkDetails;
    }
}
