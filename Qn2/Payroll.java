package Qn2;

public class Payroll{
    public static void main(String[] args){

        PermanentEmployee PE = new PermanentEmployee(1055, "Safal", 40000, 7000, 5000);
        ContractEmployee CE = new ContractEmployee(1066, "Harish", 5000, 15);

        System.out.println("Permanent Employee Details:");
        PE.displayEmployee();
        System.out.println("Total Salary: " + PE.calculateTotalSalary());

        System.out.println("Contract Employee Details:");
        CE.displayEmployee();
        System.out.println("Total Salary: " + CE.calculateTotalSalary());
    }
}