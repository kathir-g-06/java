import java.util.Scanner;
public class UserInterfaces1
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Endowmet Id");
		String endowmentId = sc.nextLine();
		System.out.println("Enter Holder Name");
		String holderName = sc.nextLine();
		System.out.println("Enter endowmentType");
		String endowmentType = sc.nextLine();
		if(endowmentType.equalsIgnoreCase("Educational"))
		{
			System.out.println("Enter RegistrationDate");
		    String registrationDate = sc.nextLine();
			System.out.println("Enter Educational Institution");
			String educationalInstitution = sc.nextLine();
			System.out.println("Enter Educational Division");
			String educationalDivision = sc.nextLine();
			EducationalEndowement obj = new EducationalEndowement(endowmentId,holderName,endowmentType,registrationDate, educationalInstitution,educationalDivision);
			System.out.println("Endowment Amount:"+ obj.calculateEndowment());
		}
		else if(endowmentType.equalsIgnoreCase("health"))
		{
		System.out.println("Enter RegistrationDate");
		String registrationDate = sc.nextLine();
		System.out.println("Enter health Care Center");
		String healthCareCenter = sc.nextLine();
		System.out.println("Enter Holder Age");
		int holderAge = sc.nextInt();
		HealthEndowment obj1 = new HealthEndowment(endowmentId,holderName,endowmentType,registrationDate,healthCareCenter,holderAge);
		System.out.println("Endowment Amount:"+ obj1.calculateEndowment());
		}
		else
		{
			System.out.println(endowmentType  +  "Invalid endowmentType");
		}
		
		
		
	}
}