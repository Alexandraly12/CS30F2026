package Vehicle;

public class Minivan extends Vehicle
{
	private double height; 
	
	public Minivan(double fCity, double fHwy, int cap, double vol, double hgt)
	{
		super(fCity, fHwy, cap, vol);
		height = hgt;
	}
	
	public double getDoor()
	{
		return height;
	}

	public String toString()
	{
		return("Minivan: " + super.toString() + "\nVehicle Height: " + height + " ft.\n");
	}
}
