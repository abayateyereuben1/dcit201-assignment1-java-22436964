// Name: Reuben Abayateye | Student ID: 22436964 | Question 2

public class Taxi extends Vehicle {
    private boolean isAirportDrop;

    public Taxi(String registrationNumber, double baseFare, boolean isAirportDrop) {
        super(registrationNumber, 4, baseFare);
        this.isAirportDrop = isAirportDrop;
    }

    @Override
    public double calculateFare(double distance) {
        double fare = baseFare + (2.00 * distance);
        if (isAirportDrop) {
            fare = fare + 5.00;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Airport Drop: " + isAirportDrop;
    }
}