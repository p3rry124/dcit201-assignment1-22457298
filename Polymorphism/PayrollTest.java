// Name: Perry Lawrence Boateng Adarkwah | Student ID: 22457298 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "S002", 20, 170),
            new CommissionEmployee("Efua Addo", "S003", 2000, 15000, 0.05),
            new Intern("Kwame Ofori", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
