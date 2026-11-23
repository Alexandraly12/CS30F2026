package UEmployee;

public abstract class UEmployee 
{
	private String firstName, lastName;
	private double Pay;
	
	public UEmployee(String fName, String lName, double pay )
	{
		firstName = fName;
		lastName = lName;
		Pay = pay;
	}
	
	public double Pay(double time, String type)
	{
		double pay = 0;
		
		if(type.equalsIgnoreCase("H"))
		{
			double payEarned;
			//take into consideration overtime
			if(time > 40)
			{
				payEarned = ((Pay * 40) + (Pay * 1.5) * (time - 40));
			}
			else
			{
				payEarned = time * Pay;
			}
			
			pay = payEarned;
		}
		else if(type.equalsIgnoreCase("S"))
		{
			double payEarned;
			
			payEarned = Pay/52 * time;
			
			pay = payEarned;
		}
		
		return pay;
		
	}
	
	public String toString()
	{	
		return("Associate: " + firstName + " " + lastName  +  "\nPay $" + Pay);
	}

}
