import enums.DrinkSize;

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

    public double calculateTotal(){
        double total = 0;

        for(MenuItem m: items){
            if(m instanceof Drink drink){
                total+= drink.calculatePrice();
            }
            if(m instanceof ChipsNSalsa chips){
                total+= chips.calculatePrice();
            }
        }




        return total;
    }
}
