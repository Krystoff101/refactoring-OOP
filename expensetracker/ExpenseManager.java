package expensetracker;

import java.util.ArrayList;

public class ExpenseManager {

    private ArrayList<Expense> expenses;

    private ExpenseManager(){
        expenses = new ArrayList<>();
    }

    public void addExpense(String description, double amount){
        expenses.add(new Expense(description, amount));
    }

}
