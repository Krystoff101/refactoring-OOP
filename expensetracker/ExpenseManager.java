package expensetracker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExpenseManager {

    private final String filePath = "Expense.txt";
    private ArrayList<Expense> expenses;

    private ExpenseManager(){
        expenses = new ArrayList<>();
    }

    public void addExpense(String description, double amount){
        expenses.add(new Expense(description, amount));
    }
    public void viewExpense(){
        if(expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
            for(int i = 0; i < expenses.size(); i++){
                Expense expense = expenses.get(i);
                System.out.println((i + 1) + ". " + expense.getDescription() + "- $" + expense.getAmount());

             }

    }
    public double getTotalExpense(){
        double total = 0;
        for(int i = 0; i < expenses.size();i++){
            Expense expense = expenses.get(i);
            total += expense.getAmount();
        }
        return total;
    }
    public Expense deleteExpense(int index){
        if(expenses.isEmpty()){
            System.out.println("No Expenses available.");
            return null;
        }
        if (index >= 0 && index < expenses.size() ){
            return expenses.remove(index);
        }
        return null;
    }
    public void saveExpenses(){
        try( FileWriter writer = new FileWriter(filePath)){
            for(Expense expense : expenses){
                writer.write(expense.getDescription() + "," + expense.getAmount() + "\n");
            }
        }catch(IOException e){
            System.out.println("ERROR! saving file " + e.getMessage());

        }
    }
}
