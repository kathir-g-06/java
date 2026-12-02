import java.util.*;
public class Test
{
	public static void main (String[] args)
	{
		Integer[] num = {10,4,2,3,73,234,63,1};
		Comparator<Integer> com = (a,b)-> b-a;		
			
	
		Arrays.sort(num,com);
		for(int n:num)
		{
			System.out.println(n);
		}
	}
}