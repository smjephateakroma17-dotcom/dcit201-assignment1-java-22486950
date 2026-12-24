// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kwame", "ST001", 3000),
            new HourlyEmployee("Ama", "ST002", 20, 170),
            new CommissionEmployee("Kofi", "ST003", 2000, 10000, 0.05),
            new Intern("Abena", "ST004")
        };

        System.out.println("--- Employee Payroll Details ---");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("--------------------------------");
        }

        System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.println("10% Bonus for Kwame: GHS " + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus for Kwame: GHS " + Payroll.calculateBonus(staff[0], 15));

    }

}