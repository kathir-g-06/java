import java.util.Scanner;
public class UserInterface2
{
	public static void main (String [] args)
	{
	 Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee Id");
        String employeeId = sc.nextLine();

        System.out.println("Enter Employee Name");
        String employeeName = sc.nextLine();

        System.out.println("Enter Department");
        String department = sc.nextLine();

        System.out.println("Enter Basic Salary");
        double basicSalary = sc.nextDouble();
		
		 Employee employee = new Employee(
            employeeId,
            employeeName,
            department,
            basicSalary);
		if (basicSalary <= 0) {
            System.out.println("Invalid basic salary");
            return;
        }
		double netSalary = employee.calculateNetSalary();

        System.out.printf("Net Salary %.2f%n", netSalary);
	}

}