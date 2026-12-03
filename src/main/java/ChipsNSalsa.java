public class ChipsNSalsa implements MenuItem{

    private String salsaType;

    public ChipsNSalsa(String salsaType) {
        this.salsaType = salsaType;
    }


    @Override
    public double calculatePrice() {
        return 1.50;
    }

    @Override
    public StringBuilder displayDetails() {
        return null;
    }
}
