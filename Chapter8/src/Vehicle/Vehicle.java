package Vehicle;

public abstract class Vehicle 
{
	double fuelEconomyCity;
    double fuelEconomyHwy;
    int seatingCapacity;
    double cargoVolume;
 
    public Vehicle(double fCity, double fHwy, int cap, double vol)
    {
    	fuelEconomyCity = fCity;
    	fuelEconomyHwy = fHwy;
    	seatingCapacity = cap;
    	cargoVolume = vol;
    }
    
    public String toString()
    {
    	return("\nFuel Economy City - " + fuelEconomyCity + " L/100 km"
    			+ "\nFuel Economy Highway - " + fuelEconomyHwy + " L/100 km"
    			+ "\nSeating Capacity - " + seatingCapacity + " people"
    			+ "\nCargo Volume - " + cargoVolume + " cubic feet.");
    }
    
}
