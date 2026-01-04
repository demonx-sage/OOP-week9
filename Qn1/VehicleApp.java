package Qn1;

public class VehicleApp{
    public static void main(String[] args)
    {
        Car c4= new Car(100, "Bugatti", 4000000, 2, "Petrol");
        c4.displayCarDetails();
        
        Bike b4= new Bike(200,"Koenigsegg", 600000, 1100);
        b4.displayBikeDetails();
    }
}