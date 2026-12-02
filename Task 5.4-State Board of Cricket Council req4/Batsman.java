public class Batsman extends Player
{
	private int noOfHundreds;
	private int noOfFifties;
	private double starRating;
	
	public Batsman()
	{
		
	}
	
	public Batsman(String playerId,String playerName,int matchesplayed,int runScored,String playingZone,int noOfHundreds,int noOfFifties,double starRating)
	{
		super(playerId,playerName,matchesplayed,runScored,playingZone);
		this.noOfHundreds = noOfHundreds;
		this.noOfFifties = noOfFifties;
		this.starRating = starRating;
	}
	public int getNoofHundreds()
	{
		return noofHundreds;
	}
	public int getNoOfFifties()
	{
		return noOfFifties;
	}
	public double getStarRating()
	{
		return starRating;
	}
	
	public void setNoOfHundreds(int noOfHundreds)
	{
		this.noOfHundreds = noOfHundreds;
	}
	public void setNoOfFifties(int noOfFties)
	{
		this.noOfFifties = noofFifties;
	}
	public void setStarRating(double starRating)
	{
		this.starRating = starRating;
	}
	
	@Override
	public void findStarRating()
	{
	starRating = ((noOfHundreds*10.0)+(noofFifties * 5.0))*getMatchesPlayed()/100;
	}
}