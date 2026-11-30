package Bank;

public class BusinessAcct extends Account
{
	double minBalance = 500;
	double charge = 10;
	
private double balance;
	
	public BusinessAcct(double bal, String fName, String lName, String st, String City, String prov, String post)
	{
		super(bal, fName, lName, st, City, prov, post);
		balance = bal;
	}
		
	public int Compare(Object b)
	{
		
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
