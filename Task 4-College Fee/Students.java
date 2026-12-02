public abstract class Students
{
protected int studentId;
protected String studentName;
protected String department;
protected String gender;
protected String category;
protected double collegeFee;
	public int getStudentId()
	{
		return studentId;
	}
	public String getStudentName()
	{
		return studentName;
	}
	public String getDepartment()
	{
		return department;
	}
	public String getGender()
	{
		return category;
	}
	public double getCollegeFee()
	{
		return collegeFee;
	}
	public void setStudentId()
	{
		this.studentId=studentId;
	}
	public void setStudentName()
	{
		this.studentName=studentName;
	}
	public void setDepartment()
	{
		this.department=department;
	}
	public void setGender()
	{
		this.gender=gender;
	}
	public void setCategory()
	{
		this.category=category;
	}
	public void setCollegeFee()
	{
		this.collegeFee=collegeFee;
	}
	public Students(int studentId,String studentName,String department,String gender,String category,double collegeFee)
	{
		this.studentId=studentId;
		this.studentName=studentName;
		this.department=department;
		this.gender=gender;
		this.category=category;
		this.collegeFee=collegeFee;
	}
	public abstract double calculateTotalFee();
}