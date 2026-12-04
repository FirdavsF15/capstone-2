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

        while(!noMore){
            System.out.println("Enter number option for meat(or 0 to stop adding): ");
            int meatOption = Integer.parseInt(scanner.nextLine());

            switch(meatOption){

                case 1 -> {
                    Meat newMeat = new Meat(MeatType.CARNE_ASADA);
                    System.out.println("Do you want extra Carne Asada? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 2 -> {
                    Meat newMeat = new Meat(MeatType.AL_PASTOR);
                    System.out.println("Do you want extra Al Pastor? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 3 -> {
                    Meat newMeat = new Meat(MeatType.CARNITAS);
                    System.out.println("Do you want extra Carnitas? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 4 -> {
                    Meat newMeat = new Meat(MeatType.POLLO);
                    System.out.println("Do you want extra Pollo? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 5 -> {
                    Meat newMeat = new Meat(MeatType.CHORIZO);
                    System.out.println("Do you want extra Chorizo? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 6 -> {
                    Meat newMeat = new Meat(MeatType.PESCADO);
                    System.out.println("Do you want extra Pescado? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newMeat.setExtra(extra.equals("Y"));
                    this.toppings.add(newMeat);
                    this.addPrice(newMeat.calculateExtraCost(mealType));
                }
                case 0->{
                    noMore = true;
                }
                default->{
                    System.out.println("Enter a valid option pleaaaseeee");
                }

            }
        }
    }

    public void addCheese(MealType mealType) {
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("Look at the menu, what cheeses do you want");
        boolean noMore = false;

        while (!noMore) {
            System.out.println("Enter number option for cheese (or 0 to stop adding): ");
            int cheeseOption = Integer.parseInt(scanner.nextLine());

            switch (cheeseOption) {

                case 1 -> {
                    Cheese newCheese = new Cheese(CheeseType.QUESO_FRESCO);
                    System.out.println("Do you want extra Queso Fresco? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 2 -> {
                    Cheese newCheese = new Cheese(CheeseType.OAXACA);
                    System.out.println("Do you want extra Oaxaca? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 3 -> {
                    Cheese newCheese = new Cheese(CheeseType.COTIJA);
                    System.out.println("Do you want extra Cotija? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 4 -> {
                    Cheese newCheese = new Cheese(CheeseType.CHEDDAR);
                    System.out.println("Do you want extra Cheddar? Enter (Y/N)");
                    String extra = scanner.nextLine();
                    newCheese.setExtra(extra.equals("Y"));
                    this.toppings.add(newCheese);
                    this.addPrice(newCheese.calculateExtraCost(mealType));
                    break;
                }
                case 0 -> {
                    noMore = true;
                }
                default -> {
                    System.out.println("Enter a valid option pleaaaseeee");
                }
            }
        }
    }

    public void addRegularTopping(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("""
                \n
                Which regular toppings do you want big bro
                """);
        boolean noMore = false;
        while(!noMore){
            System.out.print("""
                    Enter a number option from the menu(Enter 0 to stop adding): 
                    """);

            int regToppingOption = Integer.parseInt(scanner.nextLine());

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
                    System.out.println("Pick a valid option using the correct number dummy");
                }

            }
        }
    }

    public void addSauce(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("""
                
                Which sauces do you want""");
        boolean noMore = false;
        while(!noMore){
            System.out.print("""
                    Enter a number option from the menu(Enter 0 to stop adding): 
                    """);

            int sauceOption = Integer.parseInt(scanner.nextLine());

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
                    System.out.println("Pick a valid option using the correct number dummy");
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
            System.out.print("""
                    Enter a number option from the menu(Enter 0 to stop adding): 
                    """);

            int sideOption = Integer.parseInt(scanner.nextLine());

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
                    System.out.println("Pick a valid option using the correct number dummy");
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
