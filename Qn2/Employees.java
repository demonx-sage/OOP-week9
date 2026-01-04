package Qn2;

public class Employees{
    protected int employeeId;
    protected String name;
    protected double basicSalary;

    public Employees(int employeeId, String name, double basicSalary){
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateBonus(){
        return this.basicSalary * 0.10;
    }

    public void displayEmployee(){
        System.out.println("Employee ID : " + this.employeeId);
        System.out.println("Employee Name : " + this.name);
        System.out.println("Salary : " + this.basicSalary);
    }
}