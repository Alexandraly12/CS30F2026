package Bank;

public class PersonalAcct extends Account
{
	double minBalance = 100;
	double charge = 2;
	
	private double balance;
	
	public PersonalAcct(double bal, String fName, String lName, String st, String City, String prov, String post)
	{
		super(bal, fName, lName, st, City, prov, post);
		balance = bal;
	}
	
	public double Charge()
	{
		if(super.getBalance() < minBalance)
		{
			super.withdrawal(charge);
			System.out.println("**Acc balance under $100. A Charge of $2 has been added.");
		}
		return balance;
	}
	
	public String toString()
	{
		return super.toString();
	}
}
