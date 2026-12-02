public class EducationalEndowement extends Endowment
{
	private String educationalInstitution;
	private String educationalDivision;
	
	public String getEducationalInstitution()
	{
		return educationalInstitution;
	}
	public String getEductionalDivision()
	{
		return educationalDivision;
	}
	public void setEducationalInstitution(String educationalInstitution)
	{
		this.educationalInstitution = educationalInstitution;
	}
	public void setEducationalDivision(String educationalDivision)
	{
		this.educationalDivision = educationalDivision;
	}	 
	
	public EducationalEndowement(String endowmentId,String holderName,String endowmentType,String registrationDate,String educationalInstitution,String educationalDivision)
	{
		super(endowmentId,holderName,endowmentType,registrationDate);
		
		this.educationalInstitution = educationalInstitution;
		this.educationalDivision = educationalDivision;
	}
	
	public double calculateEndowment()
	{
		double endowmentAmount=0.0;
		if (educationalDivision.equalsIgnoreCase("School")) 
		{
            endowmentAmount = 30000;
	    }
	    else if (educationalDivision.equalsIgnoreCase("UnderGraduate")) 
	    {
            endowmentAmount =  60000;
	    }
	    else if (educationalDivision.equalsIgnoreCase("PostGraduate")) 
	    {
            endowmentAmount = 90000;
	    }
		return endowmentAmount;
	}
}