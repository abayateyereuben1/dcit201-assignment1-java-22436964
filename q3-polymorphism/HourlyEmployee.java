// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

public class HourlyEmployee extends Employee {
    private double hours;
    private double rate;

    public HourlyEmployee(String staffId, String staffName, double hours, double rate) {
        super(staffId, staffName, 0);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double calculatePay() {
        if (hours <= 160) {
            return hours * rate;
        }
        double regularPay = 160 * rate;
        double overtimePay = (hours - 160) * rate * 1.5;
        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly Staff";
    }
}