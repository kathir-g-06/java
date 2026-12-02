import java.util.Scanner;

public class UserInterface
{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Products products = new Products();
		int choice;
		
		do
		{
			System.out.println("1.ADD");
			System.out.println("2.Display");
			System.out.println("3.EXIT");
			System.out.println("Enter Your Choice");
			choice = sc.nextInt();
			
			switch(choice)
			{
				case 1:
					System.out.println("Enter the product");
					String product = sc.next();
					products.addProductToList(product);
					break;
					
				case 2:
					if(products.getProductList().isEmpty())
					{
						System.out.println("The list is empty");
					}
					else
					{
						products.sortProductList();
						for(String p:products.getProductList())
						{
							System.out.println(p);
						}
					}
					break;
				case 3:
						System.out.println("Thank you for using the appilcation");
						break;
			    
			}
			
		}while(choice != 3);
	}
}