import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

            System.out.println("""
                _____________________________
                _____   HOME SCREEN   _______
                _____________________________
                
                1) NEW ORDER
                0) EXIT APP
                """);

            int option = readOption("ENTER AN OPTION:");

            switch(option){
                case 1 ->{
                    createOrder();
                }
                case 0->{
                    homeExit = true;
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
                _____   ORDER SCREEN   ______
                _____________________________
               \s
                1) ADD TACO
                2) ADD DRINK
                3) ADD CHIPS AND SALSA
                4) CHECKOUT
                5) ADD SIGNATURE STREET TACOS
                0) CANCEL ORDER
                
               \s""");

            int option = readOption("ENTER AN OPTION:");

            switch(option){
                case 1 ->{
                    order.addTaco();
                }case 2 ->{
                    order.addDrink();
                }case 3 ->{
                    order.addChipsNSalsa();
                }case 4 ->{
                    if(order.getItems().isEmpty()){
                        System.out.println("Add at least a drink or chips to your tacoless order. Don't waste my time or resources!");
                        break;
                    }
                    checkoutScreen(order);
                    orderExit = true;
                }case 5 ->{
                    order.addStreetTaco();
                }
                case 0->{
                    orderExit = true;
                }
            }
        }
    }

    public static void checkoutScreen(Order order){
        System.out.println(order.displayOrder());

        System.out.println("""
                \nDo you want to:
                1) Confirm order
                2) Cancel order
                """);

            boolean isValid = false;
            while(!isValid){

                int checkoutOption = readOption("Enter an option: ");

                switch (checkoutOption) {
                    case 1 -> {
                        createReceipt(order);
                        isValid = true;
                    }
                    case 2 -> {
                        System.out.println("ORDER CANCELLED");
                        isValid = true;
                    }
                    default->{
                        System.out.println("INVALID INPUT! Enter a valid number");
                    }
                }
            }

    }

    public static void createReceipt(Order order){
        String fileName = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))+".txt";

        try{
            FileWriter fileWriter = new FileWriter("src/main/receipts/"+fileName);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);

            String receipt = order.displayOrder().toString();
            bufWriter.write(receipt);
            bufWriter.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    //helper method made due to recommendation from ninjava
    public static int readOption(String msg){

        //keep looping the while loop until we return a valid integer input back to break out of the while loop
        while(true){
            System.out.print(msg);
            String optionInput = scanner.nextLine();

            try {
                //try to store as an int and return
                int optionAsInt = Integer.parseInt(optionInput);
                return optionAsInt;
                //if it is not possible we catch the exception and the while loop continues and asks for another input
            }catch(NumberFormatException e){
                System.out.println("That wasn't a valid option! Input a integer!");
            }

        }

    }




}
