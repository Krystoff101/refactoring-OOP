package expensetracker;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExpenseTracker {
    private static final String filePath = "expenses.txt";
    public static void main(String[] args){
        ArrayList<String> expenses = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while(running){
            System.out.println("1. Add Expense");
            System.out.println("2. View Expense");
            System.out.println("3. Remove Expense");
            System.out.println("4. Save Expense");
            System.out.println("5. Load Expense");
            System.out.println("6. Exit");
            System.out.print("Enter your choice(1-6): ");
            int choice = 0;
            try{
                choice = scanner.nextInt();
                scanner.nextLine();
                
            }catch(InputMismatchException e){
                System.out.println("Invalid input! Enter a number(1-6).\n");
                scanner.nextLine();
                continue;

            }

            switch(choice){
                case 1 -> addExpense(expenses,scanner);
                case 2 -> viewExpenses(expenses);
                case 3 -> removeExpense(expenses,scanner);
                case 4 -> saveExpenses(expenses);
                case 5 -> loadExpenses(expenses);
                case 6 -> {
                            running = false;
                    System.out.println("GoodBye!");
                          }
                default -> System.out.println("Invalid choice.\n");
            }
        }



        scanner.close();
    }
    public static void addExpense(ArrayList<String> expenses, Scanner scanner){
        System.out.println("Enter Category: ");
        String category = scanner.nextLine();
        while(category.isBlank()){
            System.out.println("Category cannot be empty! Try again:");
            category = scanner.nextLine();
        }

        double amount = 0;
        boolean validAmount = false;
        while(!validAmount){
            System.out.println("Enter amount: ");
            try{
                amount = scanner.nextDouble();
                scanner.nextLine();
                validAmount = true;
            }catch (InputMismatchException e){
                System.out.println("Invalid amount! Please enter numbers only.\n");
                scanner.nextLine();
            }
        }
        String result = category + " - " + amount;
        expenses.add(result);
        System.out.println("Expense Added!\n");

    }
    public static void viewExpenses(ArrayList<String> expenses){
        if(expenses.isEmpty()){
            System.out.println("No expenses found\n");
        }
        else{
            for(String expense : expenses){
                System.out.println(expense);
            }
        }

    }

    public static void saveExpenses(ArrayList<String> expenses){
        try(FileWriter writer = new FileWriter(filePath)){
            for(String expense : expenses){
                writer.write(expense + "\n");
            }
            System.out.println("Saved!");
        }
        catch(IOException e){
            System.out.println("Error saving file");


        }
    }
    public static void loadExpenses(ArrayList<String> expenses){
            try(Scanner reader = new Scanner(new FileReader(filePath))){
                expenses.clear();
                while(reader.hasNextLine()){
                    String expense = reader.nextLine();
                    expenses.add(expense);
                }
                if (expenses.isEmpty()) {
                    System.out.println("File is empty.");
                } else {
                    System.out.println("Loaded!");
                }
            }
            catch(FileNotFoundException e){
                System.out.println("No saved expenses file found yet.\n");


            }
    }
    public static void removeExpense(ArrayList<String> expenses,  Scanner scanner){
       if(expenses.isEmpty()){
           System.out.println("No expenses to remove.\n");
           return;
       }
       for(int i = 0; i < expenses.size(); i++){
           System.out.println((i + 1) + ". " + expenses.get(i));
       }
       boolean validChoice = false;
       while(!validChoice){
           System.out.println("Enter the number to remove (or 0 to cancel):");
           try{
               int choice =scanner.nextInt();
               scanner.nextLine();
               if(choice == 0){
                   System.out.println("Cancelled.\n");
                   validChoice = true;
               }
               else if(choice >= 1 && choice <= expenses.size()){
                   String removed = expenses.remove(choice - 1);
                   System.out.println("Removed: " + removed + "\n");
                   validChoice = true;
               }
               else{
                   System.out.println("Invalid number! choose between 1 and " + expenses.size() + "\n");
               }

           }catch(InputMismatchException e){
               System.out.println("Invalid Input! enter a valid number. \n");
               scanner.nextLine();
           }
       }
    }
}
