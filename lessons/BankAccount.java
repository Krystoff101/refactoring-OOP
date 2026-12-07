package lessons;

public class BankAccount {
    private String owner;
    private double balance;

    BankAccount(String owner, double  balance){
        this.owner = owner;
        this.balance = balance;
    }
    String getOwner(){
        return this.owner;
    }
    String getBalance(){
        return "$" + this.balance;
    }
    void setOwner(){
        this.owner = owner;
    }
    void deposit(double amount){
        balance += amount;
    }
}
