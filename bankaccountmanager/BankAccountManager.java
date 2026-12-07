package bankaccountmanager;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankAccountManager {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> accountNames = new ArrayList<>();
        ArrayList<Double> balances = new ArrayList<>();
        int choice = 0;
    do{
        System.out.println("**********************");
        System.out.println("Bank Account Manager");
        System.out.println("**********************");
        System.out.println("1.Add Account");
        System.out.println("2.View Accounts");
        System.out.println("3.Deposit");
        System.out.println("4.Withdraw");
        System.out.println("5.Exit");
        System.out.print("Enter your choice(1-5): ");
        try {
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addAccount(accountNames,balances,scanner);
                case 2 -> viewAccounts(accountNames,balances);
                case 3 -> deposit(accountNames,balances,scanner);
                case 4 -> withdraw(accountNames,balances,scanner);
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option! Choose option(1-5) only");
            }

        }catch (InputMismatchException e){

            System.out.println("Invalid!!!. Use numbers only.");
            scanner.nextLine();
        }
    }while(choice !=5);
        scanner.close();
    }
    public static void addAccount(ArrayList<String> accountNames, ArrayList<Double> balances,Scanner scanner ){
        System.out.print("Enter account name: ");
        String newAccount = scanner.nextLine();

        if(accountNames.contains(newAccount)){
            System.out.println("Account Already exist!");
            return;
        }

        accountNames.add(newAccount);
        balances.add(0.0);
        System.out.println(newAccount + " Added with default balance of ₱ 0.0");


    }
    public static void viewAccounts(ArrayList<String> accountNames, ArrayList<Double> balances){
        if(accountNames.isEmpty()){
            System.out.println("No account found.");
            return;
        }
        for(int i = 0; i < accountNames.size(); i++){
            System.out.println(
                    (i + 1) + ". " +
                            accountNames.get(i) +
                            " - ₱" +
                            balances.get(i)
            );
        }
    }
    public static void deposit(ArrayList<String> accountNames, ArrayList<Double> balances,Scanner scanner) {
        if(accountNames.isEmpty()) {
            System.out.println("No accounts found");
            return;
        }
        try{
            System.out.println("Enter account number: ");
            int index = scanner.nextInt();
            scanner.nextLine();
            if(index < 0 || index >= accountNames.size()){
                System.out.println("There is no account number of that number exist.");
                return;
            }
            System.out.println("Enter amount to be deposited: ");
            double amount = scanner.nextDouble();

            if(amount <0){
                System.out.println("Invalid amount! Deposit must be greater than zero(0).");
            }
            else{
                double newBalance = balances.get(index) + amount;
                balances.set(index, newBalance);
                System.out.println("Deposit successful! \nNew Balance: ₱" + newBalance);
            }


        }catch (InputMismatchException e){
            System.out.println("Invalid input! Please enter numbers only.");

        }
    }

    public static void withdraw(ArrayList<String> accounts, ArrayList<Double> balances, Scanner scanner) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        try {
            System.out.print("Enter account index: ");
            int index = scanner.nextInt();
            scanner.nextLine(); // Clear leftover newline

            // Validate if the index exists in the ArrayList
            if (index < 0 || index >= accounts.size()) {
                System.out.println("Invalid account index! Please choose between 0 and " + (accounts.size() - 1) + ".");
                return;
            }

            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Clear leftover newline

            double currentBalance = balances.get(index);

            if (amount <= 0) {
                System.out.println("Withdrawal amount must be greater than 0.");
            } else if (amount > currentBalance) {
                System.out.println("Insufficient balance! Current balance: " + currentBalance);
            } else {
                double newBalance = currentBalance - amount;
                balances.set(index, newBalance);
                System.out.println("Withdrawal successful from " + accounts.get(index) + "! Remaining balance: " + newBalance);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numbers only.");
            scanner.nextLine(); // Clear bad input
        }
    }





}
