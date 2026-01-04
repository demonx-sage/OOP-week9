package Workshop9;

public class Scooter extends Vehicle
{
    private boolean hasGears;
    
    public Scooter(String brandName, int speed, boolean hasGears)
    {
        super(brandName, speed);
        this.hasGears = hasGears;
    }
    
    public void displayScooterDetails()
    {
        System.out.println("Brand Name of Scooter: "+ super.brandName);
        System.out.println("Speed of Scooter: "+ super.speed);
        System.out.println("Number of Gears in Car: "+ this.hasGears);
    }
}