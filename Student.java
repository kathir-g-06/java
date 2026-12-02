public class Student{
	private String name;
	private int id;
	private String address;
	private long mobileNumber;
	public Student(){
	
	}
	public Student(String name,int id,String address,long mobilenumber)//constructor
	{
		this.name=name;
		this.id=id;
		this.address=address;
		this.mobileNumber=mobileNumber;
	}
	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name=name;
	}
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id=id;
	}
	public String getAddress(){
		return address;
	}
	public void setAddress(String address){
		this.address=address;
	}
	public long getmobileNumber(){
		return mobileNumber;
	}
	public void setmobileNumber(){
		this.mobileNumber=mobileNumber;
	}
	
		public static void main(String[] args){
			Student obj = new Student();
			obj.name="kathir";
			obj.id=12;
			obj.address="chennai";
			obj.mobileNumber=9042748278L;
			System.out.println("name:"+obj.name);
			System.out.println("id:"+obj.id);
			System.out.println("address:"+obj.address);
			System.out.println("mobilenumber:"+obj.mobileNumber);
		}
	
}