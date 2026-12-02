public class shiftoperator2
{
	public static void main(String[]args)
	{
		byte a=100,b;
		int i;
		i=a>>2;
		b=(byte)(i);
		int c = a<<2;
		System.out.println("orginal value:"+a);
		System.out.println("value of c:"+c);
		System.out.println("value of i and b:"+i+" "+b);
		
	}
}