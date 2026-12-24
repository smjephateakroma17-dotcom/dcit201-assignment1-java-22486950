// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 10.00),
            new Trotro("GR-2345-24", 18, 10.00, "Madina - Legon"),
            new Taxi("GR-3456-24", 15.00, true),
            new IntercityBus("GR-4567-24", 45, 30.00, "STC"),
            new VipBus("GR-5678-24", 30, 50.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GH₵" + vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }

    }

}