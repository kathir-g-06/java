import java.util.Scanner;
public class program4{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a mark:");
		int mark = sc.nextInt();
		if(mark>=91 && mark<=100){
			System.out.println("outstanding");
		}
		else if(mark>=81 && mark<=90){
			System.out.println("excellent");
		}
		else if(mark>=71 && mark<=80){
			System.out.println("very good");
		}
		else if(mark>=61 && mark<=70){
			System.out.println("good");
		}
		else if(mark>=56 && mark<=60){
			System.out.println("average");
		}
		else if(mark>=55 && mark<=50){
			System.out.println("satisfication");
		}
		else{
			System.out.println("thank you , better next time");
		}
	}
}
		
		