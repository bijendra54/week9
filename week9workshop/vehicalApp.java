package week9workshop;


public class vehicalApp
{
    public static void main(String[] args) {
        Car c1 = new Car(1, "toyota", 50000, 4, "disel");
        c1.displayVehicleInfo();
        System.out.println("Tax: " + c1.calculateTax());
        System.out.println("Final Price: " + c1.calculateFinalPrice());
        System.out.println();

        Bike b1 = new Bike(2, "BMW", 3200000, 150);
        b1.displayVehicleInfo();
        System.out.println("Tax: " + b1.calculateTax());
        System.out.println("Final Price: " + b1.calculateFinalPrice());
    }
}
