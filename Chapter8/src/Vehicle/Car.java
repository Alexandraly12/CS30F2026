package Vehicle;

public class Car extends Vehicle
{
	private String groundClearance;
	
	public Car(double fCity, double fHwy, int cap, double vol, String clearance)
	{
		super(fCity, fHwy, cap, vol);
		groundClearance = clearance;
	}
	
	public String getClearance()
	{
		return groundClearance;
	}
	
	String getColour(String col)
	{
		String colour;
		colour = col;
		
		return colour;
	}
}
