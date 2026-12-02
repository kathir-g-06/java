public class Hosteller extends Students
{
	private int roomNumber;
	private char blockName;
	private String roomType;
	
	public int getRoomNumber()
	{
		return roomNumber;
	}
	public char getBlockName()
	{
		return blockName;
	}
	public String getRoomType()
	{
		return roomType;
	}
	
	public void setRoomNumber()
	{
		this.roomNumber=roomNumber;
	}
	public void setBlockName()
	{
		this.blockName=blockName;
	}
	public void setRoomType()
	{
		this.roomType=roomType;
	}
	
	public Hosteller(int studentId,String studentName,String department,String gender,String category,double collegeFee,int roomNumber,char blockName,String roomType)
	{
		super(studentId,studentName,department,gender,category,collegeFee);
		
		this.roomNumber=roomNumber;
		this.blockName=blockName;
		this.roomType=roomType;
	}
	public double calculateTotalFee()
	{	
		double hostelFee=0;
		double roomTypeAmount=0;
		double totalAmount=0;
		if(blockName == 'A')
		{
			hostelFee=60000;
			if(roomType.equals("AC"))
			{
			roomTypeAmount=8000;	
			}
		}
		else if(blockName == 'B')
		{
			hostelFee=50000;
			if(roomType.equals("AC"))
			{
				roomTypeAmount=5000;
			}
		}
		else if(blockName == 'C')
		{
			hostelFee=40000;
			if(roomType.equals("AC"))
			{
				roomTypeAmount=2500;
			}
		}
		totalAmount=collegeFee + hostelFee + roomTypeAmount;
		return totalAmount;
		
	}
	
}