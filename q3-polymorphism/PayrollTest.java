// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Payroll payroll = new Payroll();

        Employee e1 = new Employee("EMP01", "Adu Gyamfi", 4500.00);
        Employee e2 = new Employee("EMP02", "Castello Lukeba", 5000.00);
        Employee e3 = new HourlyEmployee("EMP03", "Kvicha Kvaratskellia", 175, 25.00);
        Employee e4 = new HourlyEmployee("EMP04", "Son Heug Min", 140, 20.00);
        Employee e5 = new CommissionEmployee("EMP05", "Jose Mourinho", 2000.00, 15000.00, 0.10);
        Employee e6 = new Intern("EMP06", "Micheal Carrick", 1200.00);

        payroll.add(e1);
        payroll.add(e2);
        payroll.add(e3);
        payroll.add(e4);
        payroll.add(e5);
        payroll.add(e6);

        System.out.println("Payslips:");
        payroll.printPayslips();

        System.out.println("\nTotal Payroll: GHS " + payroll.totalPayroll());

        System.out.println("\nEmployee Descriptions:");
        System.out.println(payroll.describe(e1));
        System.out.println(payroll.describe(e2));
        System.out.println(payroll.describe(e3));
        System.out.println(payroll.describe(e4));
        System.out.println(payroll.describe(e5));
        System.out.println(payroll.describe(e6));
    }
}