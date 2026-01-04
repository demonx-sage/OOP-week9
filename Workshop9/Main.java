package Workshop9;

public class Main
{
    public static void main(String[] args)
    {
        Car c1 = new Car("Ford", 120, 4);
        c1.displayCarDetails();
        Scooter s1 = new Scooter("Dio", 80, false);
        s1.displayScooterDetails();
    }
}