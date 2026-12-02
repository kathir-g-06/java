import java.util.Scanner;
public class UserInterface3
{
	public static void main (String [] args)
	{
		Scanner sc = new Scanner(System.in);
        Player player = null;
        int choice;

        do {
            System.out.println("1. Create player");
            System.out.println("2. Display player details");
            System.out.println("3. Exit");
            System.out.println("Enter your choice");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter player id");
                    String playerId = sc.nextLine();
                    sc.nextLine();

                    System.out.println("Enter player name");
                    String playerName = sc.nextLine();

                    System.out.println("Enter matches played");
                    int matchesPlayed = sc.nextInt();

                    System.out.println("Enter runs scored");
                    int runScored = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter playing zone");
                    String playingZone = sc.nextLine();

                    player = new Player(
                        playerId,
                        playerName,
                        matchesPlayed,
                        runScored,
                        playingZone
                    );

                    System.out.println("Player created successfully");
                    break;

                case 2:
                    if (player != null) {
                        System.out.println("Player Id: "
                                + player.getPlayerId());

                        System.out.println("Player Name: "
                                + player.getPlayerName());

                        System.out.println("Matches Played: "
                                + player.getMatchesPlayed());

                        System.out.println("Runs Scored: "
                                + player.getRunScored());

                        System.out.println("Playing Zone: "
                                + player.getPlayingZone());
                    } else {
                        System.out.println("Please create a player first");
                    }
                    break;

                case 3:
                    System.out.println(
                        "Thank you for using SBCC application"
                    );
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }
}