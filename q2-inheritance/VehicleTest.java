// Name: Daniel Darko

// ID: 22459564

// Question 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.00, "Circle - Madina");
        vehicles[1] = new Taxi("GT-5678-25", 10.00, true);
        vehicles[2] = new IntercityBus("GW-9012-24", 50, 30.00, "STC");
        vehicles[3] = new VipBus("GX-3456-25", 40, 40.00, "VIP Jeoun", true);

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20km: " + v.calculateFare(20));
            System.out.println();
        }
    }
}