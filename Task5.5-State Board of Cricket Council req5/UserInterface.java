import java.util.Scanner;


public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SBCCUtility utility = new SBCCUtility();

        while (true) {
            System.out.println("1. Validate player details");
            System.out.println("2. Create Batsman or Bowler");
            System.out.println("3. Exit");
            System.out.println("Enter your choice");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 3) {
                System.out.println(
                    "Thank you for using SBCC application"
                );
                break;
            }

            if (choice == 1 || choice == 2) {
                System.out.println("Enter the player details");

                String details = sc.nextLine();

                Player player = utility.parsePlayerDetails(details);

                if (player == null) {
                    System.out.println(
                        "Please provide a valid record"
                    );
                    continue;
                }

                if (choice == 1) {
                    System.out.println(
                        "Player id: " + player.getPlayerId()
                    );
                    System.out.println(
                        "Player name: " + player.getPlayerName()
                    );
                    System.out.println(
                        "Matches played: " + player.getMatchesPlayed()
                    );
                    System.out.println(
                        "Total runs scored: " + player.getRunScored()
                    );
                    System.out.println(
                        "Playing zone: " + player.getPlayingZone()
                    );
                } else {
                    System.out.println(
                        "Player Id: " + player.getPlayerId()
                    );
                    System.out.println(
                        "Player Name: " + player.getPlayerName()
                    );
                    System.out.println(
                        "Matches played: " + player.getMatchesPlayed()
                    );
                    System.out.println(
                        "Total runs scored: " + player.getRunScored()
                    );
                    System.out.println(
                        "Playing zone: " + player.getPlayingZone()
                    );

                    if (player instanceof Batsman) {
                        Batsman b = (Batsman) player;

                        b.findStarRating();

                        System.out.println(
                            "Number of Hundreds: "
                            + b.getNoOfHundreds()
                        );
                        System.out.println(
                            "Number of Fifties: "
                            + b.getNoOfFifties()
                        );
                        System.out.println(
                            "Star Rating: " + b.getStarRating()
                        );

                    } else if (player instanceof Bowler) {
                        Bowler b = (Bowler) player;

                        b.findStarRating();

                        System.out.println(
                            "Number of Maidens: "
                            + b.getNoOfMaiden()
                        );
                        System.out.println(
                            "Number of Hattricks: "
                            + b.getNoOfHattrick()
                        );
                        System.out.println(
                            "Star Rating: " + b.getStarRating()
                        );
                    }
                }

            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}