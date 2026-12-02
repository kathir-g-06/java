import java.util.Scanner;
public class number
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int a = sc.nextInt();
		if(a%2==0)
		{
			if((a%3==0) &&( a%8==0)){
				System.out.println("the given number is divisible by both 3 and 8");
			}
			else
			{
				System.out.println("the given number is not divisible by both 3 and 8"); 
			}
		}
		else
		{
		System.out.println("the given number is not even");	
		}
	}
}