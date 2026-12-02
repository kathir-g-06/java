import java.util.Scanner;
class UserInterface
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Id");
		int studentId = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Student name ");
		String studentName = sc.nextLine();
		System.out.println("Enter Department name ");
		String departmet = sc.nextLine();
		System.out.println("Enter gender");
		String gender = sc.nextLine();
		System.out.println("Enter category");
		String category = sc.nextLine();
		System.out.println("Enter College fee");
		double collegeFee = sc.nextDouble();
		if(category.equalsIgnoreCase("Hosteller"))
		{
			System.out.println("Enter the room number");
			int roomNumber= sc.nextInt();
			System.out.println("Enter the Block name");
			char blockName = sc.next().charAt(0);
			sc.nextLine();
			System.out.println("Enter the room Type");
			String roomType = sc.nextLine();
			Hosteller obj = new Hosteller(studentId,studentName,departmet,gender,category,collegeFee,roomNumber,blockName,roomType);
			System.out.println("Total College fee is:"+obj.calculateTotalFee());
		}
		else if (category.equalsIgnoreCase("DayScholar"))
		{
			System.out.println("Enter Bus number");	
			int busNumber=sc.nextInt();
			System.out.println("Enter the distance");	
			float distance=sc.nextFloat();
			DayScholar obj1 = new DayScholar(studentId,studentName,departmet,gender,category,collegeFee,busNumber,distance);
			System.out.println("Total College fee is:"+obj1.calculateTotalFee());
			
			
		}
		else
		{
			System.out.println("invalid category");
		}
			
		
		
		
	}
}
