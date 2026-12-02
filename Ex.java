import java.util.Scanner;
public class Ex
{
	public static void main(String[] args)
	{
		System.out.println("START");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter two number");
		int a,b,c;
		a=scanner.nextInt();
		b=scanner.nextInt();
		
		c=a+b;
		System.out.println(a+"+"+b+"="+c);
		
		c=a-b;
		System.out.println(a+"-"+b+"="+c);
		
		try
		{
			c=a/b;
			System.out.println(a+"/"+b+"="+c);
		}
		catch(Exception e)
		{
			System.out.println("Divition by zero not possible");
		}
		
		c=a*b;
		System.out.println(a+"*"+b+"="+c);
		
		
		System.out.println("END");
		
	}
}