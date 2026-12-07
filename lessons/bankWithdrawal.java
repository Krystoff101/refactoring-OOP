package lessons;

import java.util.Scanner;

public class bankWithdrawal {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int amount;
        int balance = 1000;
        System.out.print("Enter Withdrawal amount: ");
        amount = scanner.nextInt();
        String result = withdraw(balance, amount);
        System.out.println(result);

        if(result.equals("Withdrawal Successful")){
            balance -= amount;
        }
        System.out.printf("Current Balance: %d", balance);

    }
    static String withdraw(int balance, int amount){

        if(amount > balance){
            return "Insufficient Funds";
        }
        else if(amount <= 0){
            return "Invalid amount";
        }
        else
            return "Withdrawal Successful";

    }
}
