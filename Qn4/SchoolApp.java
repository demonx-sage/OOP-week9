package Qn4;

public class SchoolApp
{
    public static void main(String[] args)
    {
        Teacher t0= new Teacher(1237, "Sushil", 60000, "Programming", 10000);
        System.out.println("Teacher Salary : " + t0.calculateAnnualSalary());
        
    
        Staff s0= new Staff(2319, "Dhurba", 20000, 200, 400);
        System.out.println("Staff Salary : " + s0.calculateSalary());

        System.out.println("College Name : " + Person.collegeName);
    }
}