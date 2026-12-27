// Name: Daniel Darko
// ID: 22459564
// Question 3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Kwame Mensah", "E001", 5000);
        staff[1] = new HourlyEmployee("Ama Boateng", "E002", 30, 170);
        staff[2] = new CommissionEmployee("Kofi Asante", "E003", 4000, 20000, 0.10);
        staff[3] = new Intern("Efua Darko", "E004");

        System.out.println("=== All Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\nTotal Payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus for " + staff[0].getName() + " ===");
        System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (20%): GHS " + Payroll.calculateBonus(staff[0], 20));

        System.out.println("\n=== Describe ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}