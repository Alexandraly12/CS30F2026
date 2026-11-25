package Bank;

public class BusinessAcct extends Account
{
	double minBalance = 500;
	double charge = 10;
	
private double balance;
	
	public BusinessAcct(double bal, String fName, String lName)
	{
		super(bal, fName, lName);
		balance = bal;
	}
		
	public int Compare(Object b)
	{
		Account obj = (Account)b;
		
		if(balance < minBalance)
		{
			return -1;
		}
		else
		{
			return 0;
		}
	}
	
	public String toString()
	{
		return super.toString();
	}
}
