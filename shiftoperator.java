public class shiftoperator
{
	public static void main (String[] args)
	{
		byte a=127,b;
		int i;
		i=a<<2;
		b=(byte)(a<<2);
		System.out.println("orginal value of a:"+a);
		System.out.println("i and b:"+i+" "+b);
	}
}