package Bank;

import java.util.Scanner;

public class Bank 
{

	public static void main(String[] args) 
	{
		String action;
		BusinessAcct bAcc = (null);
		PersonalAcct pAcc = (null);
		do
		{
			Scanner input = new Scanner(System.in);
			System.out.println("Create an (A)ccount // (V)iew Account Info // (C)hange Address // (D)eposit // (W)ithdraw // (Q)uit");
			action = input.next();
			
			if(action.equalsIgnoreCase("A"))
			{
				System.out.println("Create a (B)usiness Account // Create a (P)ersonal Account");
				String type = input.next();
				
				System.out.println("Enter Your First Name: ");
				String fn = input.next();
				
				System.out.println("Enter Your Last Name: ");
				String ln = input.next();
				
				System.out.println("Enter Starting Balance: ");
				double bal = input.nextDouble();
				
				System.out.println("Enter Your Street: ");
				String st = input.next();
				
				System.out.println("Enter Your City: ");
				String city = input.next();
				
				System.out.println("Enter Your Province: ");
				String prov = input.next();
				
				System.out.println("Enter Your Postal Code: ");
				String post = input.next();
				
				if(type.equalsIgnoreCase("B"))
				{
					System.out.println("**Business Acc Notice: You must have a min. balance of $500 in your account or a charge of $10 will be added. \nDo you want to continue? (Y or N): ");
					String cont = input.next();
					
					if(cont.equalsIgnoreCase("Y"))
					{
						bAcc = new BusinessAcct(bal, fn, ln, st, city, prov, post);
						System.out.println("Business Account Created.");
						bAcc.Charge();
					}
					else
					{
						System.out.println("Account not Created.");
					}
					
				}
				else if(type.equalsIgnoreCase("P"))
				{
					System.out.println("**Personal Acc Notice: You must have a min. balance of $100 in your account or a charge of $2 will be added. \nDo you want to continue? (Y or N): ");
					String cont = input.next();
					
					if(cont.equalsIgnoreCase("Y"))
					{
						pAcc = new PersonalAcct(bal, fn, ln, st, city, prov, post);
						System.out.println("Personal Account Created.");
						pAcc.Charge();
					}
					else
					{
						System.out.println("Account not Created.");
					}
				}
			}
			
			else if(action.equalsIgnoreCase("V")) 
			{ 
				System.out.println("View (B)usiness or (P)ersonal Account?: "); 
				String acc = input.next(); 
				if(acc.equalsIgnoreCase("B")) 
				{ 
					System.out.println(bAcc); 
				} 
			
				else if(acc.equalsIgnoreCase("P")) 
				{ 
					System.out.println(pAcc); 
				}
				else
				{
					System.out.println("Invalid Selection.");
				}
			}	
			else if(action.equalsIgnoreCase("C")) 
			{ 
				System.out.println("Enter New Street: "); 
				String st = input.next(); 
				
				System.out.println("Enter New City: "); 
				String city = input.next(); 
				
				System.out.println("Enter New Province: "); 
				String prov = input.next(); 
				
				System.out.println("Enter New Postal Code: "); 
				String post = input.next(); 
				
				bAcc.changeAddress(st,city,prov,post); 
			} 
			else if(action.equalsIgnoreCase("D")) 
			{ 
				System.out.println("Deposit into (B)usiness or (P)ersonal Account?: "); 
				String acc = input.next(); 
				
				System.out.println("How much would you like to deposit?: "); 
				double dep = input.nextDouble(); 
				if(acc.equalsIgnoreCase("B")) 
				{ 
					bAcc.deposit(dep); 
				} 
				else if (acc.equalsIgnoreCase("P")) 
				{ 
					pAcc.deposit(dep); 
				}
				else
				{
					System.out.println("Invalid Selection.");
				}
			}
			else if(action.equalsIgnoreCase("W"))
			{
				System.out.println("Deposit into (B)usiness or (P)ersonal Account?: "); 
				String acc = input.next(); 
				
				System.out.println("How much would you like to withdraw?: "); 
				double with = input.nextDouble(); 
				
				if(acc.equalsIgnoreCase("B")) 
				{ 
					bAcc.withdrawal(with);
					System.out.println("Money Successfully Withdrew.");
					bAcc.Charge();
					
				} 
				else if (acc.equalsIgnoreCase("P")) 
				{ 
					pAcc.withdrawal(with); 
					System.out.println("Money Successfully Withdrew.");
					pAcc.Charge();
				}
				else
				{
					System.out.println("Invalid Selection.");
				}
			}
			
		}while(!action.equalsIgnoreCase("Q"));
	}

}
