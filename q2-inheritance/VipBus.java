// Name:Abayateye Reuben Tetteh | Student ID: 22436964 | Question 2

public class VipBus extends IntercityBus {
    private boolean wifiAvailable;

    public VipBus(String registrationNumber, int capacity, double fare, boolean airConditioned, boolean wifiAvailable) {
        super(registrationNumber, capacity, fare, airConditioned);
        this.wifiAvailable = wifiAvailable;
    }

    @Override
    public double calculateFare(double distance) {
        return super.calculateFare(distance) + 20.00;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Has WiFi: " + wifiAvailable;
    }
}