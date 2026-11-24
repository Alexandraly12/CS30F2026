package Vehicle;

public class Car extends Vehicle
{
	private double groundClearance;
	
	public Car(double fCity, double fHwy, int cap, double vol, double clearance)
	{
		super(fCity, fHwy, cap, vol);
		groundClearance = clearance;
	}
	
	public double getClearance()
	{
		return groundClearance;
	}
	
	public String toString()
	{
		return("Car: " + super.toString() + "\nGround Clearance: " + groundClearance + " cm." );
	}
}
