// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

public class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate;

    public CommissionEmployee(String staffId, String staffName, double baseSalary, double sales, double commissionRate) {
        super(staffId, staffName, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + (sales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission Staff";
    }
}