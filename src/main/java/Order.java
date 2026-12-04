import enums.DrinkSize;
import enums.MealType;
import enums.ShellType;

import java.util.ArrayList;
import java.util.Scanner;

public class Order {

    private ArrayList<MenuItem> items;

    //constructor just creates empty array list of menuItems
    public Order() {
        this.items = new ArrayList<MenuItem>();
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    //used by all add[MenuItem} methods to add to arraylist
    public void add(MenuItem item){
        items.add(item);
    }


    public void addDrink() {

        System.out.print("WE HAVE COKE OR FANTA, WHAT FLAVOR: ");
        String flavor = Main.scanner.nextLine();

        System.out.print("""
                1)SMALL
                2)MEDIUM
                3)LARGE
                
                """);
        int size = Main.readOption("WHAT SIZE:");

        Drink newDrink = new Drink();
        newDrink.setFlavor(flavor);
        switch(size){
            case 1->{newDrink.setSize(DrinkSize.SMALL);}
            case 2->{newDrink.setSize(DrinkSize.MEDIUM);}
            case 3->{newDrink.setSize(DrinkSize.LARGE);}
            default->{
                System.out.println("Not a valid option! Try again");
            }

        }

        this.items.add(newDrink);

    }


    public void addChipsNSalsa(){
        //Firdavs's taco shop has one flavor of salsa
        ChipsNSalsa chips = new ChipsNSalsa("PICO");

        this.items.add(chips);
    }

    public void addTaco(){

        //create a new taco object using a parameterless constructors, setters and other methods are used to change fields
        Taco newTaco = new Taco();

        //helper function to print menu
        tacoMenuPrint();

        boolean isValidShell=false;
        do{
            int shellOption = Main.readOption("PICK WHAT TACO SHELL YOU WANT(1, 2, 3, 4): ");
            switch(shellOption){
                case 1->{
                    newTaco.setShell(ShellType.CORN);
                    isValidShell = true;
                }
                case 2->{
                    newTaco.setShell(ShellType.FLOUR);
                    isValidShell = true;
                }
                case 3->{
                    newTaco.setShell(ShellType.HARD_SHELL);
                    isValidShell = true;
                }
                case 4->{
                    newTaco.setShell(ShellType.BOWL);
                    isValidShell = true;
                }
                default->{
                    System.out.println("Not a valid option! Try again");
                }
            }
        }while(!isValidShell);


        boolean isValidSize = false;
        do {
            int sizeOption = Main.readOption("PICK WHAT SIZE YOU WANT YOUR MEAL(1, 2, 3): ");

            //each taco has a total price field, choosing a size will set the base price of this taco to the correct amount
            //before any more toppings are added
            switch (sizeOption) {
                case 1 -> {
                    newTaco.setMeal(MealType.SINGLE);
                    newTaco.addPrice(3.50);
                    isValidSize = true;
                }
                case 2 -> {
                    newTaco.setMeal(MealType.THREE_TACO);
                    newTaco.addPrice(5.00);
                    isValidSize = true;
                }
                case 3 -> {
                    newTaco.setMeal(MealType.BURRITO);
                    newTaco.addPrice(8.50);
                    isValidSize = true;
                }
                default->{
                    System.out.println("Not a valid option! Try again");
                }
            }
        }while(!isValidSize);

        //CALLS HELPER FUNCTIONS TO ADD ALL DIFFERENT TOPPINGS FOR THE TACO
        newTaco.addMeat(newTaco.getMeal());

        newTaco.addCheese(newTaco.getMeal());

        newTaco.addRegularTopping();

        newTaco.addSauce();

        newTaco.addSide();

        System.out.print("Do you want your taco/burrito covered in salsa? (y/n) : ");
        String salsaChoice = Main.scanner.nextLine().toLowerCase();
        newTaco.setSalsa(salsaChoice.equals("y"));

        System.out.print("Do you want your taco/burrito covered in queso? (y/n) : ");
        String quesoChoice = Main.scanner.nextLine().toLowerCase();
        newTaco.setQueso(quesoChoice.equals("y"));


        this.items.add(newTaco);
    }



    //Trying to implement the bonus work
    public void addStreetTaco() {
        StreetTacos streetTacos = new StreetTacos();
        System.out.println();
        System.out.println("ADDING STREET TACO");
        System.out.print("""
                Do you want to make changes to it?
                1) yes
                2) no
                """);

        int streetTacoOption = Main.readOption("Enter an option: ");

        switch(streetTacoOption){
            case 1->{
                System.out.println("Lets make changes");
                streetTacos.addRegularTopping();
                streetTacos.addMeat(streetTacos.getMeal());
                streetTacos.addCheese(streetTacos.getMeal());
                streetTacos.addSauce();
                streetTacos.addSide();
                this.items.add(streetTacos);
            }case 2->{
                this.items.add(streetTacos);
            }

        }
    }



    public double calculateTotal(){
        double total = 0;

        //use for each loop to go through all MenuItems in this order object
        //the use of the interface MenuItem allows all classes that implement MenuItem to
        // all have the calculatePrice() method but implemented differently
        for(MenuItem m: items){
            total+=m.calculatePrice();
        }

        return total;
    }

    public StringBuilder displayOrder(){
        StringBuilder orderDetails = new StringBuilder();

        orderDetails.append("""
                _______________________________________
                |               ORDER                 |
                _______________________________________""");

        for(MenuItem m:items){
            orderDetails.append('\n').append(m.displayDetails());
        }
        orderDetails.append("\n\n_______________________________________");
        orderDetails.append("\n|ORDER TOTAL: \t\t $").append(this.calculateTotal());
        orderDetails.append("\n_______________________________________");

        return orderDetails;

    }




    private void tacoMenuPrint() {
        System.out.println("""
        ============================================================
                           BUILD YOUR TACO
        ============================================================

        TACO SHELL                         TACO SIZE
        1) Corn                            1) Single
        2) Flour                           2) 3-Taco
        3) Hard Shell                      3) Burrito
        4) Bowl

        MEAT                               CHEESE
        1) Carne Asada                     1) Queso Fresco
        2) Al Pastor                       2) Oaxaca
        3) Carnitas                        3) Cotija
        4) Pollo                           4) Cheddar
        5) Chorizo
        6) Pescado

        REGULAR TOPPINGS                   SAUCES
        1) Lettuce                         1) Salsa Verde
        2) Cilantro                        2) Salsa Roja
        3) Onions                          3) Chipotle
        4) Tomatoes                        4) Habanero
        5) Jalapenos                       5) Extra Hot
        6) Radishes
        7) Pico de Gallo
        8) Guacamole
        9) Corn

        SIDES
        1) Lime Wedges
        2) Crema

        ============================================================
                      CUSTOMIZE YOUR TACO!
        ============================================================
        """);
    }

}
