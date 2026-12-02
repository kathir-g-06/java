


public class SBCCUtility
{
	public Player parsePlayerDetails(String playerDetails)
	{
		String[] details = playerDetails.split(":");
		
		String playerId = details[0];
		String playerName = details[1];
		int matchesPlayed = Integer.parseInt(details[2]);
		
		String[] runs = new String[matchesPlayed];
		
		
		for(int i = 0; i < matchesPlayed; i++)
		{
			runs[i] = details[3 + i];
		}
		
		String playingZone = details[3 + matchesPlayed];
		
		Player player = new Player();
		
		int totalRuns = player.calculateTotalRuns(runs);
		
		Player playerDetailsObject = new Player(playerId,playerName,matchesPlayed,totalRuns,playingZone);
		
		return playerDetailsObject;
	}
}