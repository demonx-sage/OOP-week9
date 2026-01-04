package Qn3;

public class CurrentAccount extends BankAccount{
    protected double overdraftLimit;

    public CurrentAccount(int accountNumber, String accountholderName, double balance, double overdraftLimit){
        super(accountNumber, accountholderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    boolean withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn amount : " + amount);
            System.out.println("Current Balance : " + balance);
            return true;
        }
        else {
            System.out.println("Withdrawal failed! Exceeds overdraft limit.");
            return false;
        }
    }
}