package expensetracker;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ExpenseManager expenseManager = new ExpenseManager();
        expenseManager.loadExpenses();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while(running){
            System.out.println("1. Add Expense");
            System.out.println("2. View Expense");
            System.out.println("3. Total Expenses");
            System.out.println("4. Remove Expense");
            System.out.println("5. Save Expense");
            System.out.println("6. Load Expense");
            System.out.println("7. Exit");
            System.out.print("Enter your choice(1-7): ");
            int choice = 0;
            try{
                choice = scanner.nextInt();
                scanner.nextLine();
                
            }catch(InputMismatchException e){
                System.out.println("Invalid input! Enter a number(1-7).\n");
                scanner.nextLine();
                continue;

            }

            switch(choice){
                case 1 -> {
                    System.out.println("Enter description: ");
                    String description = scanner.nextLine();
                    System.out.println("Enter amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    expenseManager.addExpense(description, amount);
                }
                case 2 -> expenseManager.viewExpense();
                case 3 -> {
                    System.out.println("Total: $" + expenseManager.getTotalExpense());
                }
                case 4 -> {
                    expenseManager.viewExpense();
                    System.out.println("Enter expense number to delete: ");
                    int expenseNumber = scanner.nextInt();
                    scanner.nextLine();
                    Expense deletedExpense =
                            expenseManager.deleteExpense(expenseNumber - 1);

                    if(deletedExpense != null){
                        System.out.println(
                                "Deleted: " +
                                        deletedExpense.getDescription()
                        );
                    }else{
                        System.out.println("Invalid expense number.");
                    }

                }
                case 5 -> {
                    expenseManager.saveExpenses();
                    System.out.println("Expenses saved.");
                }
                case 6 -> {
                    expenseManager.loadExpenses();
                    System.out.println("Expenses loaded.");
                }
                case 7 -> {
                            running = false;
                    System.out.println("GoodBye!");
                          }
                default -> System.out.println("Invalid choice.\n");
            }
        }



        scanner.close();
    }

}
