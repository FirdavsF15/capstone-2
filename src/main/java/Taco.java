import enums.MealType;
import enums.RegularTopping;
import enums.ShellType;

import java.util.ArrayList;
import java.util.Scanner;

public class Taco implements MenuItem{

    private ArrayList<Topping> toppings;
    private double price;
    private MealType meal;
    private ShellType shell;

    public Taco() {
        this.toppings = new ArrayList<>();
        this.price = 0.00;
        this.meal = null;
        this.shell = null;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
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

    public void addTopping(){
        Scanner scanner = new Scanner(System.in);

        boolean noMore = false;
        while(!noMore){
            System.out.print("""
                    Which regular topping do you want big bro
                    
                    1)Lettuce
                    2)Cilantro
                    3)Onions
                    4)Tomatoes
                    5)Jalapenos
                    6)Radishes
                    7)Pico de gallo
                    8)Guacamole
                    9)Corn
                    0) NO MORE ITS TOO MUCH!
                    
                    Choose one: 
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
                case 10->{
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
        return 0;
    }

    @Override
    public StringBuilder displayDetails() {
            StringBuilder details = null;

            for(Topping t: toppings){
                if(t instanceof Regular){
                    Regular top = (Regular) t;
                    details.append(top.getName().name());
                }

            }


            return details;

    }
}
