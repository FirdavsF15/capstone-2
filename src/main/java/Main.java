import java.util.Scanner;

public class Main {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        homeScreen();

    }

    public static void homeScreen(){
        boolean homeExit = false;
        System.out.println();


        while(!homeExit){

            System.out.print("""
                _____________________________
                _____   HOME SCREEN   _______
                _____________________________
                
                1) NEW ORDER
                0) EXIT APP
                
                ENTER AN OPTION: 
                """);

            int option = Integer.parseInt(scanner.nextLine());

            switch(option){
                case 1 ->{
                    System.out.println("Added option");
                    createOrder();
                    break;
                }
                case 0->{
                    homeExit = true;
                    break;
                }
            }
        }

    }

    public static void createOrder(){
        boolean orderExit = false;
        System.out.println();

        Order order = new Order();


        while(!orderExit){

            System.out.print("""
                _____________________________
                _____   ORDER SCREEN   _______
                _____________________________
               \s
                1) ADD TACO
                2) ADD DRINK
                3) ADD CHIPS AND SALSA
                4) CHECKOUT
                0) CANCEL ORDER
               \s
                ENTER AN OPTION:\s
               \s""");

            int option = Integer.parseInt(scanner.nextLine());

            switch(option){
                case 1 ->{
                    System.out.println("Added taco");
                    break;
                }case 2 ->{
                    order.addDrink();
                    break;
                }case 3 ->{
                    System.out.println("Added Chips and Salsa");
                    break;
                }case 4 ->{
                    System.out.println("moved to checkout screen");
                    break;
                }case 0->{
                    orderExit = true;
                    break;
                }
            }
        }
    }


}
