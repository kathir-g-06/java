import java.util.Scanner;
import java.io.*;

public class Ex2
{
	public static String readData() throws ArrayIndexOutOfBoundsException, FileNotFoundException, Exception
	{
		Scanner scanner=null;
		
		String data="";
		
			File file = new File("Myfile.txt");
			 scanner = new Scanner(file);
		
		data=scanner.nextLine();
		
		return data;
		
	}
	
	
	public static String read() throws ArrayIndexOutOfBoundsException, FileNotFoundException, Exception
	{
		return readData();
	}
	
	
	public static void main(String[] args)
	{
		String s ="";
		String myData="";
		try
		{
			 myData = read();
			 s=args[2];
			 int n = Integer.parseInt(s);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array outof bound");
		}
		catch (FileNotFoundException e)
		{
			System.out.println("File can't able to read");
		}
		catch (Exception e)
		{
			System.out.println("General Exception");
		}
		
		System.out.println(myData);
		
		
		System.out.println("Exit");
	}
}