// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return "Hours worked: " + hourly.getHoursWorked();

        } else if (e instanceof CommissionEmployee commission) {
            return "Sales total: GHS " + commission.getSalesTotal();

        } else if (e instanceof Intern) {
            return "Fixed stipend: GHS 1200";

        } else {
            return "Salaried employee";
        }
    }

}