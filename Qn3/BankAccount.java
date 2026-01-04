package Qn3;

public class BankAccount{
    protected int accountNumber;
    protected String accountholderName;
    protected double balance;

    public BankAccount(int accountNumber, String accountholderName, double balance){
        this.accountNumber = accountNumber;
        this.accountholderName = accountholderName;
        this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
    }

    public double getBalance(){
        return balance;
    }
        
    public void displayAccountInfo() {
        System.out.println("Account Number : " + this.accountNumber);
        System.out.println("Account Holder : " + this.accountholderName);
        System.out.println("Balance : " + this.balance);
    }
}