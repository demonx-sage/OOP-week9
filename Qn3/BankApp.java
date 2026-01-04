package Qn3;

public class BankApp{
    public static void main(String[] args){
        
        SavingsAccount SA = new SavingsAccount(44468, "Shyam", 40000, 5);
        SA.displayAccountInfo();
        SA.deposit(8000);
        System.out.println("Interest : " + SA.calculateInterest());

        System.out.println("---------------------");

        CurrentAccount CA = new CurrentAccount(55589, "Hari", 50000, 13000);
        CA.displayAccountInfo();
        CA.deposit(7000);
        CA.withdraw(20000);   
        System.out.println("Final Balance : " + CA.getBalance());
    }
}