package lessons;

import java.util.Scanner;

public class ticketChecker {
    static Scanner scanner = new Scanner(System.in);

    static String checkTicket() {

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();

        if (age <= 0) {
            return "Invalid Age";
        } else if (age < 18) {
            return "Child Ticket";
        } else if (age >= 18 && age <= 59) {
            return "Adult Ticket";
        } else {
            return "Senior Ticket";
        }


    }

    public static void main(String[] args) {
        boolean isRunning = true;
        while (isRunning) {
            System.out.println(checkTicket());

            System.out.println("Check another age? (y/n): ");
            char choice = scanner.next().charAt(0);

            if(choice == 'n' || choice == 'N'){
                isRunning = false;
                System.out.println("Program ended.");
            }



        }
    }
}
