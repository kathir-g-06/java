public class method{

int add(int a , int b){
	int c=a+b;
	//System.out.println(c);
	return c;
}
public static void main(String[] args){
	method obj = new method();
	//System.out.println(obj.add(5,6));
	int m=obj.add(9,4);
	System.out.println("the addtion of two numbers:" + m);
}


}