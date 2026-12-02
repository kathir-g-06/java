public class Employee
{
	private String employeeId;
	private String employeeName;
	private String department;
	private double basicSalary;
	
	public String getEmployeeId()
	{
		return employeeId;
	}
	public String getEmplyeeName()
	{
		return employeeName;
	}
	public String getDepartment()
	{
		return department;
	}
	public double getBasicSalary()
	{
		return basicSalary;
	}
	public void setEmployeeId(String EmployeeId)
	{
		this.employeeId = employeeId;
	}
	public void setEmployeeName(String EmployeeName)
	{
		this.employeeName = employeeName;
	}
	public void setDepartment(String department)
	{
		this.department = department;
	}
	public void setBasicSalary(double basicSalary)
	{
		this.basicSalary = basicSalary;
	}
	
	public Employee(String employeeId,String employeeName,String department,double basicSalary)
{
	this.employeeId = employeeId;
	this.employeeName = employeeName;
	this.department = department;
	this.basicSalary = basicSalary;
}
	public double calculateNetSalary()
	{
		double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
		double grossSalary = basicSalary + hra + da;
		double pf = basicSalary * 0.12;
		double netSalary = grossSalary - pf;
		return netSalary;
	}
	
}