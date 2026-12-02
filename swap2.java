import java.util.Scanner;
public class swap2
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a first strig");
		string a=sc.nextLine();
		System.out.print("enter a second string:
		System.out.println("before swapping:a="+a+",b="+b);
		a=a+b;
		b=a.substring(0,a.length()-b.length());
		a=a.substring(b.length());
		System.out.println("after swapping:a="+a+",b="+b);
	}
}