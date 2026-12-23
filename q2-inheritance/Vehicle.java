//Abayateye Reuben Tetteh | Student ID: 22436964 | Question 2

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public Vehicle(String registrationNumber, int seats, double fare) {
        this.registrationNumber = registrationNumber;
        this.capacity = seats;
        this.baseFare = fare;
    }

    public double calculateFare(double distance) {
        return baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDetails() {
        return getClass().getSimpleName() + " (" + registrationNumber + ") - Capacity: " + capacity + ", Base Fare: GHS " + baseFare;
    
    }
}