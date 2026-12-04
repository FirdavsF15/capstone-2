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
    public double calculateExtraCost() {
        return 0;
    }
}
