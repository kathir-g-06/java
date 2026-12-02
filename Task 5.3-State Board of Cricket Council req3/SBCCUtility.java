public class SBCCUtility {

    public boolean validatePlayerId(String playerId) {

        if (playerId == null ||
            !playerId.matches("[A-Z]{4}[0-9]{4}[A-Z]")) {
            return false;
        }

        return true;
    }

    public Player parsePlayerDetails(String playerDetails) {

        if (playerDetails == null) {
            return null;
        }

        String[] details = playerDetails.split(":", -1);

        if (details.length < 9) {
            return null;
        }

        String playerId = details[0];

        if (!validatePlayerId(playerId)) {
            return null;
        }

        String playerName = details[1];
        int matchesPlayed = Integer.parseInt(details[2]);

        String[] runs = new String[matchesPlayed];

        for (int i = 0; i < matchesPlayed; i++) {
            runs[i] = details[i + 3];
        }

        String playingZone = details[matchesPlayed + 3];

        Player player = new Player();
        int totalRuns = player.calculateTotalRuns(runs);

        return new Player(
            playerId,
            playerName,
            matchesPlayed,
            totalRuns,
            playingZone
        );
    }
}
