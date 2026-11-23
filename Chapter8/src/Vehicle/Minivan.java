package Vehicle;

public class Minivan extends Vehicle
{
	private String doorType;
	
	public Minivan(double fCity, double fHwy, int cap, double vol, String door)
	{
		super(fCity, fHwy, cap, vol);
		doorType = door;
	}

}
