

public class Lab02 {
    public static void main(String[] args) {
        AirPurifier purifier1 = new AirPurifier("hacavkvacv", 3500, 25, 25, 50);

        AirPurifier purifier2 = new AirPurifier("vnasvohvio", 5000, 30, 30, 60);

        System.out.println("=== AirPurifier 1 ===");

        purifier1.turnOn();
        purifier1.setFanSpeed(2);
        purifier1.setAuto();
        purifier1.displayInfo();

        System.out.println("\n=== AirPurifier 2 ===");

        purifier2.turnOn();
        purifier2.setFanSpeed(3);
        purifier2.setManual();
        purifier2.displayInfo();

        System.out.println("\n=== Turn Off ===");

        purifier1.turnOff();

        System.out.println("\nTotal Air Purifiers: " + AirPurifier.getTotalAirPurifiers());
    }

}

