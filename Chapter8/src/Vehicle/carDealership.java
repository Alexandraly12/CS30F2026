package Vehicle;

import java.util.Scanner;

public class carDealership {

	public static void main(String[] args) 
	{
		Truck trk = new Truck(15, 11.3, 5, 60, 6500);
		
		Minivan van = new Minivan(12.5, 9, 8, 143, 6);
		
		Car car = new Car(11, 8.7, 5, 15, 15);
		
		Scanner input = new Scanner(System.in);
		
		String done;
		System.out.println("Do you want to (B)rowse exisiting vehicles OR (C)ustomize your own");
		String yn = input.next();
		
		do
		{	
			System.out.println("Choose Vehicle Type You Are Interested In (T)ruck, (M)inivan, or (C)ar: ");
			String type = input.next();
			
			if(yn.equalsIgnoreCase("B"))
			{
				if(type.equalsIgnoreCase("T"))
				{
					System.out.println(trk);
				}
				else if(type.equalsIgnoreCase("M"))
				{
					System.out.print(van);
				}
				else if(type.equalsIgnoreCase("C"))
				{
					System.out.println(car);
				}
			}	
			else if(yn.equalsIgnoreCase("C"))
			{
				System.out.println("Enter Vehicle Fuel Economy in the City: ");
				double cityEco = input.nextDouble();
				System.out.println("Enter Vehicle Fuel Economy on the Highway: ");
				double HwyEco = input.nextDouble();
				System.out.println("Enter Vehicle Seating Capacity: ");
				int cap = input.nextInt();
				System.out.println("Enter Vehicle Cargo Volume: ");
				double cargoVol = input.nextDouble();
				
				if(type.equalsIgnoreCase("T"))
				{
					System.out.println("Enter Towing Capacity: ");
					double towCap = input.nextDouble();
					System.out.println(new Truck(cityEco, HwyEco, cap, cargoVol, towCap));
				}
				else if (type.equalsIgnoreCase("M"))
				{
					System.out.println("Enter Vehicle Height: ");
					double height = input.nextDouble();
					System.out.println(new Minivan(cityEco, HwyEco, cap, cargoVol, height));
				}
				else if (type.equalsIgnoreCase("C"))
				{
					System.out.println("Enter Vehicle Ground Clearance: ");
					double clearance = input.nextDouble();
					System.out.println(new Car(cityEco, HwyEco, cap, cargoVol, clearance));
				}
			}
			
			System.out.println("\nEnter (Q) to Quit If You Are Satified With The Vehicle, or (T) to Try Again.");
			done = input.next();
			
		}while(!done.equalsIgnoreCase("Q"));
	}

}
