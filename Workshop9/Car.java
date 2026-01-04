package Workshop9;

public class Car extends Vehicle
{
    private int doors;
    
    //taking value from parent by using parameters
    public Car(String brandName, int speed, int doors)
    {
        super(brandName, speed);
        this.doors = doors;
    }
    
    //to print car details
    public void displayCarDetails()
    {
        System.out.println("Brand Name of Car: "+ super.brandName);
        System.out.println("Speed of Car: "+ super.speed);
        System.out.println("Number of doors of Car: "+ this.doors);
    }
}