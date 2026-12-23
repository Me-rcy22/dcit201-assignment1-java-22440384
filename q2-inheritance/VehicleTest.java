// Name: Mercy Akanyele | ID: 22440384 | Question: Q2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GH-1212-24", 15, 3.0, "Circle - Legon"),
            new Taxi("GW-0013-23", 5.0, true),
            new IntercityBus("GA-2012-24", 45, 20.0, "STC"),
            new VipBus("GH-2010-25", 36, 30.0, "OA Travel", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf(Locale.US, "%s | Fare (%.0f km): GHS %.2f%n",
                v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }
    }
}
