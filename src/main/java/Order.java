import enums.DrinkSize;
import enums.MealType;
import enums.ShellType;

import java.util.ArrayList;
import java.util.Scanner;

public class Order {

    private ArrayList<MenuItem> items;

    public Order() {
        this.items = new ArrayList<MenuItem>();
    }

    public void add(MenuItem item){
        items.add(item);
    }

    public void addDrink() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("WE HAVE COKE OR FANTA, WHAT FLAVOR: ");
        String flavor = scanner.nextLine();

        System.out.print("""
                1)SMALL
                2)MEDIUM
                3)LARGE
                
                WHAT SIZE:
                """);
        int size = Integer.parseInt(scanner.nextLine());

        Drink newDrink = new Drink();
        newDrink.setFlavor(flavor);
        switch(size){
            case 1->{newDrink.setSize(DrinkSize.SMALL);}
            case 2->{newDrink.setSize(DrinkSize.MEDIUM);}
            case 3->{newDrink.setSize(DrinkSize.LARGE);}

        }

        this.items.add(newDrink);

    }

    public void addChipsNSalsa(){
        ChipsNSalsa chips = new ChipsNSalsa("PICO");

        this.items.add(chips);
    }

    public void addTaco(){
        Scanner scanner = new Scanner(System.in);
        Taco newTaco = new Taco();

        tacoMenuPrint();

        System.out.print("PICK WHAT TACO SHELL YOU WANT(1, 2, 3, 4): ");
        int shellOption = Integer.parseInt(scanner.nextLine());

        switch(shellOption){
            case 1->{newTaco.setShell(ShellType.CORN);}
            case 2->{newTaco.setShell(ShellType.FLOUR);}
            case 3->{newTaco.setShell(ShellType.HARD_SHELL);}
            case 4->{newTaco.setShell(ShellType.BOWL);}
        }

        System.out.print("PICK WHAT SIZE YOU WANT YOUR MEAL(1, 2, 3): ");
        int sizeOption = Integer.parseInt(scanner.nextLine());

        switch(sizeOption){
            case 1->{
                newTaco.setMeal(MealType.SINGLE);
                newTaco.addPrice(3.50);
            }
            case 2->{
                newTaco.setMeal(MealType.THREE_TACO);
                newTaco.addPrice(5.00);
            }
            case 3->{
                newTaco.setMeal(MealType.BURRITO);
                newTaco.addPrice(8.50);
            }
        }

        //CALLS HELPER FUNCTIONS TO ADD ALL DIFFERENT TOPPINGS FOR THE TACO
        newTaco.addMeat(newTaco.getMeal());

        newTaco.addCheese(newTaco.getMeal());

        newTaco.addRegularTopping();

        newTaco.addSauce();

        newTaco.addSide();

        System.out.print("Do you want your taco/burrito covered in salsa? (y/n) : ");
        String salsaChoice = scanner.nextLine().toLowerCase();
        newTaco.setSalsa(salsaChoice.equals("y"));

        System.out.print("Do you want your taco/burrito covered in queso? (y/n) : ");
        String quesoChoice = scanner.nextLine().toLowerCase();
        newTaco.setQueso(quesoChoice.equals("y"));


        this.items.add(newTaco);
    }



    public double calculateTotal(){
        double total = 0;

        for(MenuItem m: items){
            if(m instanceof Drink drink){
                total+= drink.calculatePrice();
            }
            if(m instanceof ChipsNSalsa chips){
                total+= chips.calculatePrice();
            }
            if(m instanceof Taco taco){
                total+= taco.calculatePrice();
            }


        }




        return total;
    }

    public void displayOrder(){
        StringBuilder orderDetails = new StringBuilder();

        orderDetails.append("""
                ________________________
                |        ORDER         |
                ________________________""");

        for(MenuItem m:items){
            orderDetails.append('\n').append(m.displayDetails());
        }

        System.out.println(orderDetails);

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
