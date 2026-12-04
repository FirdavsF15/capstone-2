import enums.*;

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

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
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
        Scanner scanner = new Scanner(System.in);

        System.out.println("Look at the menu, what meats do you want");
        boolean noMore = false;

        //while loop so we let the user choose how many meats they want to add
        while(!noMore){
            int meatOption = Main.readOption("Enter number option for meat(or 0 to stop adding): ");

            switch(meatOption){

                case 1 -> {
                    //create a newMeat, don't add it to the taco yet
                    Meat newMeat = new Meat(MeatType.CARNE_ASADA);
                    //ask if they want extra of that meat
                    System.out.println("Do you want extra Carne Asada? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    //if they want extra, use a setter
                    newMeat.setExtra(extra.equals("Y"));
                    //now we can add this meat to the toppings list and update the price since it is a premium topping
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 2 -> {
                    Meat newMeat = new Meat(MeatType.AL_PASTOR);
                    System.out.println("Do you want extra Al Pastor? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 3 -> {
                    Meat newMeat = new Meat(MeatType.CARNITAS);
                    System.out.println("Do you want extra Carnitas? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 4 -> {
                    Meat newMeat = new Meat(MeatType.POLLO);
                    System.out.println("Do you want extra Pollo? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 5 -> {
                    Meat newMeat = new Meat(MeatType.CHORIZO);
                    System.out.println("Do you want extra Chorizo? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 6 -> {
                    Meat newMeat = new Meat(MeatType.PESCADO);
                    System.out.println("Do you want extra Pescado? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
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
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("Look at the menu, what cheeses would you like");
        boolean noMore = false;

        while (!noMore) {

            int cheeseOption = Main.readOption("Enter number option for cheese (or 0 to stop adding): ");

            switch (cheeseOption) {

                case 1 -> {
                    Cheese newCheese = new Cheese(CheeseType.QUESO_FRESCO);
                    System.out.println("Do you want extra Queso Fresco? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 2 -> {
                    Cheese newCheese = new Cheese(CheeseType.OAXACA);
                    System.out.println("Do you want extra Oaxaca? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 3 -> {
                    Cheese newCheese = new Cheese(CheeseType.COTIJA);
                    System.out.println("Do you want extra Cotija? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 4 -> {
                    Cheese newCheese = new Cheese(CheeseType.CHEDDAR);
                    System.out.println("Do you want extra Cheddar? Enter (Y/N)");
                    String extra = scanner.nextLine().toUpperCase();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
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
        Scanner scanner = new Scanner(System.in);

        System.out.print("""
                \n
                Which regular toppings would you like to add
                """);
        boolean noMore = false;
        while(!noMore){

            int regToppingOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(regToppingOption){
                case 1->{
                    this.toppings.add(new Regular(RegularTopping.LETTUCE));
                }
                case 2->{
                    this.toppings.add(new Regular(RegularTopping.CILANTRO));
                }
                case 3->{
                    this.toppings.add(new Regular(RegularTopping.ONIONS));
                }
                case 4->{
                    this.toppings.add(new Regular(RegularTopping.TOMATOES));
                }
                case 5->{
                    this.toppings.add(new Regular(RegularTopping.JALAPENOS));
                }
                case 6->{
                    this.toppings.add(new Regular(RegularTopping.RADISHES));
                }
                case 7->{
                    this.toppings.add(new Regular(RegularTopping.PICO));
                }
                case 8->{
                    this.toppings.add(new Regular(RegularTopping.GUAC));
                }
                case 9->{
                    this.toppings.add(new Regular(RegularTopping.CORN));
                }
                case 0->{
                    noMore=true;
                }
                default->{
                    System.out.println("Pick a valid option using the correct numbe please.");
                }

            }
        }
    }

    public void addSauce(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                
                Which sauces would you like""");
        boolean noMore = false;
        while(!noMore){

            int sauceOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(sauceOption){
                case 1->{
                    this.toppings.add(new Sauce(SauceType.SALSA_VERDE));
                }
                case 2->{
                    this.toppings.add(new Sauce(SauceType.SALSA_ROJA));
                }
                case 3->{
                    this.toppings.add(new Sauce(SauceType.CHIPOTLE));
                }
                case 4->{
                    this.toppings.add(new Sauce(SauceType.HABANERO));
                }
                case 5->{
                    this.toppings.add(new Sauce(SauceType.EXTRA_HOT));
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
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                
                Which sides do you want""");
        boolean noMore = false;
        while(!noMore){

            int sideOption = Main.readOption("Enter a number option from the menu(Enter 0 to stop adding):");

            switch(sideOption){
                case 1->{
                    this.toppings.add(new Side(SideType.LIME_WEDGES));
                }
                case 2->{
                    this.toppings.add(new Side(SideType.CREMA));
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

            return details;

    }
}
