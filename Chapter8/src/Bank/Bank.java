package Bank;

import java.util.Scanner;

public class Bank 
{

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Add a (B)usiness Account // Add a (P)ersonal Account // (V)iew Account Info // (D)eposit // (W)ithdraw");
		String action = input.next();
		
		if(action.equalsIgnoreCase("B"))
		{
			System.out.println("**You must have a min. balance of $500 in your account or a charge of $10 will be added. Do you want to continue? (Y or N): ");
			String cont = input.next();
			
			if(cont.equalsIgnoreCase("Y"))
			{
				System.out.println("Enter Your First Name: ");
				String fn = input.next();
				
				System.out.println("Enter Your Last Name: ");
				String ln = input.next();
				
				System.out.println("Enter Starting Balance: ");
				double bal = input.nextDouble();
				
				BusinessAcct bAcc = new BusinessAcct(bal, fn, ln);
			}
			
		}
		else if(action.equalsIgnoreCase("P"))
		{
			System.out.println("**You must have a min. balance of $100 in your account or a charge of $2 will be added. Do you want to continue? (Y or N): ");
			String cont = input.next();
			
			if(cont.equalsIgnoreCase("Y"))
			{
				System.out.println("Enter Your First Name: ");
				String fn = input.next();
				
				System.out.println("Enter Your Last Name: ");
				String ln = input.next();
				
				System.out.println("Enter Starting Balance: ");
				double bal = input.nextDouble();
				
				PersonalAcct pAcc = new PersonalAcct(bal, fn, ln);
			}
		}
		else if(action.equalsIgnoreCase("V"))
		{
			System.out.println("View (B)usiness or (P)ersonal Account?: ");
			
		}

	}

}
