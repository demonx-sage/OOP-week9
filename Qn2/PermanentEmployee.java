package Qn2;

class PermanentEmployee extends Employees{
    double HRA;
    double DA;
    
    public PermanentEmployee(int employeeId, String name, double basicSalary, double HRA, double DA){
        super(employeeId, name, basicSalary);
        this.HRA = HRA;
        this.DA = DA;
    }
    
    public double calculateTotalSalary(){
        return this.basicSalary + this.HRA + this.DA + super.calculateBonus();
    }
}