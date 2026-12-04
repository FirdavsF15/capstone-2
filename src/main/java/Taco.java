import enums.*;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Taco implements MenuItem{

    private ArrayList<Topping> toppings;
    private double price;
    private MealType meal;
    private ShellType shell;
    private boolean salsa;
    private boolean queso;

    public Taco() {
        this.toppings = new ArrayList<>();
        this.price = 0.00;
        this.meal = null;
        this.shell = null;
        this.salsa = false;
        this.queso = false;
    }

    public Taco(ArrayList<Topping> toppings, double price, MealType meal, ShellType shell, boolean salsa, boolean queso) {
        this.toppings = toppings;
        this.price = price;
        this.meal = meal;
        this.shell = shell;
        this.salsa = salsa;
        this.queso = queso;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setSalsa(boolean salsa) {
        this.salsa = salsa;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    //important method that is called every time a decision about the taco is made to update the total price of the taco
    public void addPrice(double cost) {
        this.price+= cost;
    }

    public MealType getMeal() {
        return meal;
    }

    public void setMeal(MealType meal) {
        this.meal = meal;

    }

    public ShellType getShell() {
        return shell;
    }

    public void setShell(ShellType shell) {
        this.shell = shell;

    }

    public void addMeat(MealType mealType){

        boolean[] meats = {false,false,false,false,false,false};

        System.out.println("Look at the menu, what meats do you want");
        boolean noMore = false;

        //while loop so we let the user choose how many meats they want to add
        while(!noMore){
            int meatOption = Main.readOption("Enter number option for meat(or 0 to stop adding): ");

            switch(meatOption){

                case 1 -> {
                    if (!meats[0]) {
                        Meat newMeat = new Meat(MeatType.CARNE_ASADA);
                        System.out.print("\t*Do you want extra Carne Asada? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[0] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 2 -> {
                    if (!meats[1]) {
                        Meat newMeat = new Meat(MeatType.AL_PASTOR);
                        System.out.print("\t*Do you want extra Al Pastor? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[1] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 3 -> {
                    if (!meats[2]) {
                        Meat newMeat = new Meat(MeatType.CARNITAS);
                        System.out.print("\t*Do you want extra Carnitas? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[2] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 4 -> {
                    if (!meats[3]) {
                        Meat newMeat = new Meat(MeatType.POLLO);
                        System.out.print("\t*Do you want extra Pollo? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[3] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 5 -> {
                    if (!meats[4]) {
                        Meat newMeat = new Meat(MeatType.CHORIZO);
                        System.out.print("\t*Do you want extra Chorizo? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[4] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 6 -> {
                    if (!meats[5]) {
                        Meat newMeat = new Meat(MeatType.PESCADO);
                        System.out.print("\t*Do you want extra Pescado? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newMeat.setExtra(extra.equals("Y"));
                        this.toppings.add(newMeat);
                        this.addPrice(newMeat.calculateExtraCost(mealType));
                        meats[5] = true;
                    } else {
                        System.out.println("You already have that meat silly");
                    }
                }
                case 0->{
                    noMore = true;
                }
                default->{
                    System.out.println("Enter a valid option please");
                }

            }
        }
    }

    //follows the exact same concept as addMeat but for cheese
    public void addCheese(MealType mealType) {

        boolean[] cheeses = {false,false,false,false};
        System.out.println();
        System.out.println("Look at the menu, what cheeses would you like");
        boolean noMore = false;

        while (!noMore) {

            int cheeseOption = Main.readOption("Enter number option for cheese (or 0 to stop adding): ");

            switch (cheeseOption) {

                case 1 -> {
                    if (!cheeses[0]) {
                        Cheese newCheese = new Cheese(CheeseType.QUESO_FRESCO);
                        System.out.print("\t*Do you want extra Queso Fresco? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newCheese.setExtra(extra.equals("Y"));
                        this.toppings.add(newCheese);
                        this.addPrice(newCheese.calculateExtraCost(mealType));
                        cheeses[0] = true;
                    } else {
                        System.out.println("You already have that cheese silly");
                    }
                }
                case 2 -> {
                    if (!cheeses[1]) {
                        Cheese newCheese = new Cheese(CheeseType.OAXACA);
                        System.out.print("\t*Do you want extra Oaxaca? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newCheese.setExtra(extra.equals("Y"));
                        this.toppings.add(newCheese);
                        this.addPrice(newCheese.calculateExtraCost(mealType));
                        cheeses[1] = true;
                    } else {
                        System.out.println("You already have that cheese silly");
                    }
                }
                case 3 -> {
                    if (!cheeses[2]) {
                        Cheese newCheese = new Cheese(CheeseType.COTIJA);
                        System.out.print("\t*Do you want extra Cotija? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newCheese.setExtra(extra.equals("Y"));
                        this.toppings.add(newCheese);
                        this.addPrice(newCheese.calculateExtraCost(mealType));
                        cheeses[2] = true;
                    } else {
                        System.out.println("You already have that cheese silly");
                    }
                }
                case 4 -> {
                    if (!cheeses[3]) {
                        Cheese newCheese = new Cheese(CheeseType.CHEDDAR);
                        System.out.print("\t*Do you want extra Cheddar? Enter (Y/N): ");
                        String extra = Main.scanner.nextLine().toUpperCase();
                        newCheese.setExtra(extra.equals("Y"));
                        this.toppings.add(newCheese);
                        this.addPrice(newCheese.calculateExtraCost(mealType));
                        cheeses[3] = true;
                    } else {
                        System.out.println("You already have that cheese silly");
                    }
                }
                case 0 -> {
                    noMore = true;
                }
                default -> {
                    System.out.println("Enter a valid option please");
                }
            }
        }
    }

    public void addRegularTopping(){

        boolean[] toppings = {false, false, false, false, false, false, false, false, false};

        System.out.print("""
                \n
                Which regular toppings would you like to add
                """);
        boolean noMore = false;
        while(!noMore){

            int regToppingOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(regToppingOption){
                case 1 -> {
                    if (!toppings[0]) {
                        this.toppings.add(new Regular(RegularTopping.LETTUCE));
                        toppings[0] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 2 -> {
                    if (!toppings[1]) {
                        this.toppings.add(new Regular(RegularTopping.CILANTRO));
                        toppings[1] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 3 -> {
                    if (!toppings[2]) {
                        this.toppings.add(new Regular(RegularTopping.ONIONS));
                        toppings[2] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 4 -> {
                    if (!toppings[3]) {
                        this.toppings.add(new Regular(RegularTopping.TOMATOES));
                        toppings[3] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 5 -> {
                    if (!toppings[4]) {
                        this.toppings.add(new Regular(RegularTopping.JALAPENOS));
                        toppings[4] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 6 -> {
                    if (!toppings[5]) {
                        this.toppings.add(new Regular(RegularTopping.RADISHES));
                        toppings[5] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 7 -> {
                    if (!toppings[6]) {
                        this.toppings.add(new Regular(RegularTopping.PICO));
                        toppings[6] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 8 -> {
                    if (!toppings[7]) {
                        this.toppings.add(new Regular(RegularTopping.GUAC));
                        toppings[7] = true;
                    } else {
                        System.out.println("You already have that topping silly!");
                    }
                }
                case 0->{
                    noMore=true;
                }
                default->{
                    System.out.println("Pick a valid option using the correct number please.");
                }

            }
        }
    }

    public void addSauce(){

        boolean[] sauces = {false, false, false, false, false};


        System.out.println("""
                
                Which sauces would you like""");
        boolean noMore = false;
        while(!noMore){

            int sauceOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(sauceOption){
                case 1 -> {
                    if (!sauces[0]) {
                        this.toppings.add(new Sauce(SauceType.SALSA_VERDE));
                        sauces[0] = true;
                    } else {
                        System.out.println("You already have that sauce silly!");
                    }
                }
                case 2 -> {
                    if (!sauces[1]) {
                        this.toppings.add(new Sauce(SauceType.SALSA_ROJA));
                        sauces[1] = true;
                    } else {
                        System.out.println("You already have that sauce silly!");
                    }
                }
                case 3 -> {
                    if (!sauces[2]) {
                        this.toppings.add(new Sauce(SauceType.CHIPOTLE));
                        sauces[2] = true;
                    } else {
                        System.out.println("You already have that sauce silly!");
                    }
                }
                case 4 -> {
                    if (!sauces[3]) {
                        this.toppings.add(new Sauce(SauceType.HABANERO));
                        sauces[3] = true;
                    } else {
                        System.out.println("You already have that sauce silly!");
                    }
                }
                case 5 -> {
                    if (!sauces[4]) {
                        this.toppings.add(new Sauce(SauceType.EXTRA_HOT));
                        sauces[4] = true;
                    } else {
                        System.out.println("You already have that sauce silly!");
                    }
                }
                case 0->{
                    noMore=true;
                }
                default->{
                    System.out.println("Pick a valid option using the correct number please.");
                }

            }
        }

    }

    public void addSide(){

        boolean[] side = {false, false};

        System.out.println("""
                
                Which sides do you want""");
        boolean noMore = false;
        while(!noMore){

            int sideOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(sideOption){
                case 1->{
                    if(!side[0]){
                        this.toppings.add(new Side(SideType.LIME_WEDGES));
                        side[0] = true;
                    }else{
                        System.out.println("You already have that side silly!");
                    }

                }
                case 2->{
                    if(!side[1]){
                        this.toppings.add(new Side(SideType.CREMA));
                        side[1] = true;
                    }else{
                        System.out.println("You already have that side silly!");
                    }

                }
                case 0->{
                    noMore=true;
                }
                default->{
                    System.out.println("Pick a valid option using the correct number please");
                }

            }
        }

    }

    @Override
    public double calculatePrice() {
        return price;
    }

    @Override
    public StringBuilder displayDetails() {
            StringBuilder details = new StringBuilder();

            details.append("\n|\t").append(this.getMeal().name()).append(" " + this.getShell().name() + " taco");

            //go through all the toppings per taco and get their enums, use .name() to make it a string and append to a StringBuilder
            //for a full list of taco details that is returned so it can be stored or printed later on
            for(Topping t: toppings){
                if(t instanceof Meat){
                    Meat meat = (Meat) t;
                    details.append("\n|\t\t").append(meat.getMeat().name()).append("\t\t\t+$").append(meat.calculateExtraCost(this.meal));
                }
                if(t instanceof Cheese){
                    Cheese cheese = (Cheese) t;
                    details.append("\n|\t\t").append(cheese.getCheeseType().name()).append("\t\t\t+$").append(cheese.calculateExtraCost(this.meal));

                }

                if(t instanceof Regular){
                    Regular top = (Regular) t;
                    details.append("\n|\t\t").append(top.getName().name());
                }

                if(t instanceof Sauce){
                    Sauce sauce = (Sauce) t;
                    details.append("\n|\t\t").append(sauce.getSauceType().name());
                }

                if(t instanceof Side){
                    Side side = (Side) t;
                    details.append("\n|\t\t").append(side.getSideType().name());
                }

            }

        if (salsa){
            details.append("\n|\t\tCovered in salsa");
        }
        if (queso){
            details.append("\n|\t\tCovered in queso");
        }

            return details;

    }
}
