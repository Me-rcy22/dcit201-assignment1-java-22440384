// Name: Mercy Akanyele | ID: 22440384 | Question: Q3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Dr. Ali", "STF-01", 6500.0),
            new HourlyEmployee("Emmanuel Akanyele", "STF-02", 30.0, 175.0),
            new CommissionEmployee("Modesta Adwoa", "STF-03", 2000.0, 25000.0, 0.08),
            new Intern("Yaw Owusu", "STF-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf(Locale.US, "Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Bonus (10%%) for %s: GHS %.2f%n",
            staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.US, "Bonus (15%%) for %s: GHS %.2f%n",
            staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}