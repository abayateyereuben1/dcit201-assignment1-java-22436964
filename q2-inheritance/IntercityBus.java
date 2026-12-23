// Name:Abayateye Reuben Tetteh | Student ID: 22436964 | Question 2

public class IntercityBus extends Vehicle {
    private boolean airConditioned;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, boolean airConditioned) {
        super(registrationNumber, capacity, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double distance) {
        double fare = baseFare + (0.80 * distance);
        if (airConditioned) {
            fare = fare + 15.00;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Has AC: " + airConditioned;
    }
}