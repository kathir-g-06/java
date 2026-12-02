public class HealthEndowment extends Endowment
{
	private String healthCareCenter;
    private int holderAge;
	
	public String getHealthCareCenter()
	{
		return healthCareCenter;
	}
	public int getholderAge()
	{
		return holderAge;
	}
	public void setHealthCareCenter(String healthCareCenter)
	{
		this.healthCareCenter = healthCareCenter;
	}
	public void setholderAge(int holderAge)
	{
		this.holderAge = holderAge;
	}
	
	public HealthEndowment(String endowmentId,String holderName,String endowmentType,String registrationDate,String healthCareCenter,int holderAge)
	{
		super(endowmentId,holderName,endowmentType,registrationDate);
		
		this.healthCareCenter = healthCareCenter;
		this.holderAge = holderAge;
	}
	
	public double calculateEndowment()
	{
	  double endowmentAmount=0.0;
	  if(holderAge<=30)
	  {
		endowmentAmount = 12000;
	  }
	   else if(holderAge>=30 && holderAge<=60)
	   {
		endowmentAmount = 200000;
	   }
	   else if(holderAge>=60)
	   {
		   endowmentAmount = 500000;
	   }
	   return endowmentAmount;
	
	}
	
	
}
	
	