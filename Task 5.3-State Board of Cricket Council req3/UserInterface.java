
import java.util.Scanner;

public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SBCCUtility utility = new SBCCUtility();

        while (true) {

            System.out.println("1. Validate player details");
            System.out.println("2. Exit");
            System.out.println("Enter your choice");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("Enter the player details");
                String playerDetails = sc.nextLine();

                Player player =
                    utility.parsePlayerDetails(playerDetails);

                if (player == null) {

                    System.out.println(
                        "Please provide a valid record"
                    );

                } else {

                    System.out.println(
                        "Player id: " + player.getplayerId()
                    );

                    System.out.println(
                        "Player name: " + player.getplayerName()
                    );

                    System.out.println(
                        "Matches played: " + player.getmatchesPlayed()
                    );

                    System.out.println(
                        "Total runs scored: " + player.getrunScored()
                    );

                    System.out.println(
                        "Playing zone: " + player.getplayingZone()
                    );
                }

            } else if (choice == 2) {

                System.out.println(
                    "Thank you for using SBCC application"
                );

                break;

            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}
