package Qn2;

class ContractEmployee extends Employees{
    int workingDays;
    
    public ContractEmployee(int employeeId, String name, double basicSalary, int workingDays){
        super(employeeId, name, basicSalary);
        this.workingDays = workingDays;
    }
    
    public double calculateTotalSalary(){
        return super.basicSalary * this.workingDays;
    }
}