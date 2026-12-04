import enums.*;

import java.util.ArrayList;

public class StreetTacos extends Taco {

    public StreetTacos() {

        /*this.toppings = new ArrayList<>();
        this.price = 0.00;
        this.meal = null;
        this.shell = null;
        this.salsa = false;
        this.queso = false;
         */
        //create a fully empty taco using the parameterless constructor from the parent class
        super();
        //now we are going to set the street taco stuff specifically
        ArrayList<Topping> toppings = new ArrayList<>();
        Regular top1 = new Regular(RegularTopping.ONIONS);
        Regular top2 = new Regular(RegularTopping.CILANTRO);
        Sauce sauce1 = new Sauce(SauceType.SALSA_VERDE);
        Side side1 = new Side(SideType.LIME_WEDGES);
        toppings.add(top1);
        toppings.add(top2);
        toppings.add(sauce1);
        toppings.add(side1);
        setToppings(toppings);
        setPrice(7.00);
        setMeal(MealType.THREE_TACO);
        setShell(ShellType.CORN);
        setSalsa(false);
        setQueso(false);
    }








}
