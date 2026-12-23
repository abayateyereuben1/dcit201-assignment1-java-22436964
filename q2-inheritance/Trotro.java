// Name:Abayateye Reuben Tetteh | Student ID: 22436964 | Question 2

public class Trotro extends Vehicle {
    private String destination;

    public Trotro(String registrationNumber, int capacity, double fare, String destination) {
        super(registrationNumber, capacity, fare);
        this.destination = destination;
    }

    @Override
    public double calculateFare(double distance) {
        return baseFare + (0.50 * distance);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Destination: " + destination;
    }
}