public class AirPurifier {

    boolean isOn;
    int fanSpeed;
    double price;
    double wide;
    double length;
    double high;
    String model;
    boolean autoMode;

    static int totalAirPurifiers = 0;

    public AirPurifier(String model, double price, double wide, double length, double high) {
        this.model = model;
        this.price = price;
        this.wide = wide;
        this.length = length;
        this.high = high;
        this.isOn = false;
        this.fanSpeed = 0;
        this.autoMode = false;

        totalAirPurifiers++;
    }
    void turnOn() {
        isOn = true;
        System.out.println(model + " is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println(model + " is OFF");
    }

    void setFanSpeed(int fanSpeed) {
        if (fanSpeed >= 0 && fanSpeed <= 3) {
            this.fanSpeed = fanSpeed;
            System.out.println("Fan speed = " + fanSpeed);
        } else {
            System.out.println("Invalid fan speed!");
        }
    }

    void setAuto() {
        autoMode = true;
        System.out.println("Auto mode is ON");
    }

    void setManual() {
        autoMode = false;
        System.out.println("Manual mode is ON");
    }

    static int getTotalAirPurifiers() {
        return totalAirPurifiers;
    }

    void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Width: " + wide);
        System.out.println("Length: " + length);
        System.out.println("Height: " + high);
        System.out.println("Power: " + (isOn ? "ON" : "OFF"));
        System.out.println("Fan Speed: " + fanSpeed);
        System.out.println("Mode: " +
                (autoMode ? "Auto" : "Manual"));
    }
}
