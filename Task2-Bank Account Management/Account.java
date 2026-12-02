 public class Account
{
	private String accountNumber;
	private String holderName;
	private String accountType;
	private double balance;
	
	public Account(String accountNumber,String holderName,String accountType,double balance)
	{

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }
	
	public String getAccountNumber()
	{
		return accountNumber;
	}
	public String getHolderName()
	{
		return holderName;

	}
	public String getAccountType()
	{
		return accountType;
	}
	public double getBalance()
	{
		return balance;
	}
	public void setAccountNumber(String accountNumber)
	{
		this.accountNumber = accountNumber;
	}
	public void setHolderName(String holderName)
	{
		this.holderName = holderName;
	}
	public void setAccountType(String accountType)
	{
		this.accountType = accountType;
	}
	public void setBalance(double balance)
	{
		this.balance = balance;
	}
	
	public void deposit(double amount) 
	{
		balance = balance + amount;
	}
	public boolean withdraw(double amount)
	{
		if (amount <= balance)
		{
			balance = balance - amount;
			return true;
		}
		else
		{
			return false;
		}
	}
}

