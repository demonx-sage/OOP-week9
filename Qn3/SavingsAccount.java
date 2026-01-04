package Qn3;

public class SavingsAccount extends BankAccount{
    protected double interestRate;
    
    public SavingsAccount(int accountNumber, String accountholderName, double balance, double interestRate){
        super(accountNumber, accountholderName, balance);
        this.interestRate = interestRate;
    }
    
    public double calculateInterest(){
       return super.getBalance() * interestRate / 100;
    }
}