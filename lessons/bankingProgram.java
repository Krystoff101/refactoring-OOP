package lessons;

import java.util.Scanner;

public class bankingProgram {

    static boolean continueTransaction(Scanner scanner){
        System.out.println("\ntry another transactions (y/n): ");
        char choice = scanner.next().charAt(0);
        return choice == 'y' || choice == 'Y';
    }
    static double deposit(double balance, double amount){
            if(amount <=0){
                System.out.println("Amount must be greater than 0");

            }
            else {
                balance += amount;
            }
                 return balance;
    }
    static double withdraw(double balance, double amount){
        if(amount <= 0 ){
            System.out.println("Invalid Amount");
        }
        else if (amount > balance){
            System.out.println("Insufficient funds");
        }
        else{
            balance -= amount;
        }
                return balance;
    }
    static void showBalance(double balance){
        System.out.printf("Your current balance: %.2f",balance);
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        double balance = 1000;
        double amount;
        int choice;
        int transactions = 0;
        while(isRunning){

        System.out.println("\n======= BANK MENU========");
        System.out.println("1.Show Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");

        System.out.print("Enter your choice (1-4): ");
        choice = scanner.nextInt();

        switch(choice) {
            case 1 -> {
                showBalance(balance);
            }
            case 2 -> {
                System.out.print("Enter The amount to deposit: ");
                amount = scanner.nextDouble();
                double oldbalance = balance;
                balance = deposit(balance, amount);
                double result = balance;
                if(oldbalance != balance){
                    System.out.println("Deposit Success");
                    System.out.printf("Current Balance: %.2f\n", result);
                    transactions++;
                    System.out.println("Total transactions: " + transactions);

                }
            }
            case 3 -> {
                System.out.print("Enter The amount to withdraw: ");
                amount = scanner.nextDouble();
                double oldbalance = balance;
                balance = withdraw(balance, amount);
                double result = balance;
                if(balance == 0){
                    System.out.println("Your balance now is 0");
                }
                if(oldbalance != balance){
                    System.out.print("Withdraw Successful\n");
                    System.out.printf("Current Balance: %.2f\n", result);
                    transactions++;
                    System.out.println("Total transactions: " + transactions);

                }

            }
            case 4 -> {
                System.out.println("Total transactions: " + transactions);
                System.out.printf("Final balance: %.2f\n", balance);
                System.out.println("Thanks you for using the bank. come again");
                isRunning = false;
            }
            default -> System.out.println("Invalid choice");

        }
        if(choice >=1 && choice <=3){
            isRunning = continueTransaction(scanner);
            if(!isRunning){
                System.out.println("GOODBYE");
            }
        }
        }
        scanner.close();

    }
}

