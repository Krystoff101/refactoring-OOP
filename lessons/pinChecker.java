package lessons;

import java.util.Scanner;

public class pinChecker {

    static String checkPin(int pin) {
        if (pin == 1234) {
            return "Access Granted";
        } else {
            return "Access Denied";
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        int attempt = 0;
        while (isRunning) {
            System.out.print("Enter Pin: ");
            int pin = scanner.nextInt();
            String result = checkPin(pin);
            System.out.println(result);
           if(result.equals("Access Denied")) {
               attempt++;
               if(attempt ==3){
                   isRunning = false;
                   System.out.println("You already attempted 3 times. Program closing");
               }
           }
            if(isRunning){
                System.out.println("\ntry again (y/n): ");
                char choiceTwo = scanner.next().charAt(0);
                if(choiceTwo == 'n' || choiceTwo == 'N'){
                    isRunning = false;
                    System.out.println("Goodbye");
                }
            }



        }
        System.out.printf("Wrong attempts: %d", attempt);


    }
}

