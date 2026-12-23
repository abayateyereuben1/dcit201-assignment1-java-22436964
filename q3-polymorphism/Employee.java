// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

public class Employee {
    private String staffId;
    private String staffName;
    protected double monthlySalary;

    public Employee(String staffId, String staffName, double monthlySalary) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.monthlySalary = monthlySalary;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Full-Time Staff";
    }

    public String getId() {
        return staffId;
    }

    public String getName() {
        return staffName;
    }

    @Override
    public String toString() {
        return staffId + " - " + staffName + " (" + getRole() + "): GHS " + calculatePay();
    }
}