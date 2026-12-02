



import java.util.Scanner;


public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SBCCUtility utility = new SBCCUtility();

        int choice;

        do {
            System.out.println("1. Parse the player details and create player");
            System.out.println("2. Exit");
            System.out.println("Enter your choice");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.println("Enter the player details");

                    String input = sc.nextLine();

                    Player player = utility.parsePlayerDetails(input);

                    System.out.println("Player id: " + player.getplayerId());

                    System.out.println("Player name: " + player.getplayerName());

                    System.out.println("Matches played: " +player.getmatchesPlayed());

                    System.out.println("Total runs scored: " +player.getrunScored());

                    System.out.println("Playing zone: " +player.getplayingZone());

                    break;

                case 2:
                    System.out.println(
                        "Thank you for using SBCC application"
                    );
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 2);
    }
}
