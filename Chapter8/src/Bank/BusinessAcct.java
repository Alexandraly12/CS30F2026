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
		
	public double Charge()
	{
		if(super.getBalance() < minBalance)
		{
			super.withdrawal(charge);
			System.out.println("**Acc balance under $500. A Charge of $10 has been added.");
		}
		return balance;
	}
	
	public String toString()
	{
		return super.toString();
	}
}
