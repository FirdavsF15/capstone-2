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
                    break;
                }
                case 0->{
                    homeExit = true;
                    break;
                }
            }
        }

    }
}
