public class Player
{
	String playerId;
	String playerName;
	int matchesPlayed;
	int runScored;
	String playingZone;
	
	public Player()
	{
		
	}
	
	public Player(String playerId,String playerName,int matchesPlayed,int runScored,String playingZone)
	{
		this.playerId = playerId;
		this.playerName = playerName;
		this.matchesPlayed = matchesPlayed;
		this.runScored = runScored;
		this.playingZone = playingZone;
	}
	
	public String getplayerId()
	{
		return playerId;
	}
	public String getplayerName()
	{
		return playerName;
	}
	public int getmatchesPlayed()
	{
		return matchesPlayed;
	}
	public int getrunScored()
	{
		return runScored;
	}
	public String getplayingZone()
	{
		return playingZone;
	}
	
	public void setPlayerId(String playerId)
	{
		this.playerId = playerId;
	}
	public void setplayerName(String playerName)
	{
		this.playerName = playerName;
	}
	public void setmatchesPlayed(int matchesPlayed)
	{
		this.matchesPlayed = matchesPlayed;
	}
	public void setrunScored(int runScored)
	{
		this.runScored = runScored;
	}
	public void setplayingZone(String playingZone)
	{
		this.playingZone = playingZone;
	}
	
	public int calculateTotalRuns(String[]runScored)
	{
		int total = 0;

        for (String run : runScored) 
		{
            total += Integer.parseInt(run);
        }

        return total;
	}
}