import java.util.Scanner;
public class UserInterfaces {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Number");
        String accountNumber = sc.nextLine();
		//sc.nextLine();
        System.out.println("Enter Account Holder Name");
        String holderName = sc.nextLine();

        System.out.println("Enter Account Type");
        String accountType = sc.nextLine();

        System.out.println("Enter Initial Balance");
        double balance = sc.nextDouble();

        // Create object using constructor
        Account account = new Account(
            accountNumber,
            holderName,
            accountType,
            balance
        );

        // Validate initial balance
        if (balance < 0) {
            System.out.println("Invalid initial balance");
            return;
        }

        System.out.println("Enter Deposit Amount");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);

        System.out.println("Enter Withdraw Amount");
        double withdrawAmount = sc.nextDouble();

        boolean result = account.withdraw(withdrawAmount);

        if (!result) {
            System.out.println("Insufficient balance");
        }

        System.out.printf("Final Balance %.2f%n",account.getBalance());
    }
}
