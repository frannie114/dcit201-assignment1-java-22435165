// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 3: Polymorphisn

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi", "S01", 4000),
            new HourlyEmployee("Yaw", "H01", 20, 170),
            new CommissionEmployee("Abena", "C01", 2000, 10000, 0.05),
            new Intern("Kojo", "I01")
        };
        for (Employee e : staff) System.out.println(e);
        System.out.println("Total: " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): " + Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) System.out.print(Payroll.describe(e));
    }
}