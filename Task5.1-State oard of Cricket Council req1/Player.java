public class Player
{
	private String playerId;
	private String playerName;
	int matchesPlayed;
	int runScored;
	String playingZone;
	
	public String getPlayerId()
	{
		return playerId;
	}
	public String getPlayerName()
	{
		return playerName;
	}
	public int getMatchesPlayed()
	{
		return matchesPlayed;
	}
	public int getRunScored()
	{
		return runScored;
	}
	public String getPlayingZone()
	{
		return playingZone; 
	}
	public void setPlayerId(String playerId)
	{
		this.playerId = playerId;
	}
	public void setPlayerName(String playerName)
	{
		this.playerName = playerName;
	}
	public void setMatchesPlayed(int matchesPlayed)
	{
		this.matchesPlayed = matchesPlayed;
	}
	public void setRunScored(int runScored)
	{
		this.runScored = runScored;
	}
	public void setPlayingZone(String playingZone)
	{
		this.playingZone = playingZone;
	}
	public Player(String playerId,
	String playerName,
	int matchesPlayed,
	int runScored,
	String playingZone)
	{
		this.playerId = playerId;
		this.playerName = playerName;
		this.matchesPlayed = matchesPlayed;
		this.runScored = runScored;
		this.playingZone = playingZone;
	}
}