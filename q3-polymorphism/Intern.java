// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

public class Intern extends Employee {
    private double allowance;

    public Intern(String staffId, String staffName, double allowance) {
        super(staffId, staffName, allowance);
        this.allowance = allowance;
    }

    @Override
    public double calculatePay() {
        return allowance;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}