package Vehicle;

public class Truck extends Vehicle
{
	private double towingCapacity;
	
	public Truck(double fCity, double fHwy, int cap, double vol, double tow)
	{
		super(fCity, fHwy, cap, vol);
		towingCapacity = tow;
	}
	
	public double getTowingCap()
	{
		return towingCapacity;
	}
	
	public String toString()
	{
		return("Truck: " + super.toString() + "\nTowing Capacity: " + towingCapacity + " kg." );
	}

}
