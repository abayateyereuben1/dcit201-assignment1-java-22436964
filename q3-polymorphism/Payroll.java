// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

import java.util.ArrayList;
import java.util.List;

public class Payroll {
    private List<Employee> staffList;

    public Payroll() {
        staffList = new ArrayList<>();
    }

    public void add(Employee e) {
        if (e != null) {
            staffList.add(e);
        }
    }

    public double totalPayroll() {
        double sum = 0.0;
        for (int i = 0; i < staffList.size(); i++) {
            sum = sum + staffList.get(i).calculatePay();
        }
        return sum;
    }

    public void printPayslips() {
        for (int i = 0; i < staffList.size(); i++) {
            System.out.println(staffList.get(i));
        }
    }

    public String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " is paid hourly with overtime above 160 hours.";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " earns a base salary plus commission on sales.";
        } else if (e instanceof Intern in) {
            return in.getName() + " is an intern receiving a monthly stipend.";
        } else {
            return e.getName() + " is a full-time salaried employee.";
        }
    }
}