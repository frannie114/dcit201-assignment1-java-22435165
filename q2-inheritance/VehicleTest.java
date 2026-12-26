// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3, "Circle - Madina"),
            new Taxi("GT-5678-23", 5, true),
            new IntercityBus("AS-1111-22", 45,20, "STC"),
            new VipBus("GW-2222-25", 35,20, "VIP", true)
        };
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}