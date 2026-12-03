import enums.RegularTopping;

public class Regular implements Topping{

    private RegularTopping name;

    public Regular(RegularTopping name) {
        this.name = name;
    }

    public RegularTopping getName() {
        return name;
    }

    public void setName(RegularTopping name) {
        this.name = name;
    }

    @Override
    public double calculateExtraCost() {
        return 0;
    }
}
