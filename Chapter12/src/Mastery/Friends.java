package Mastery;

import java.util.Scanner;

public class Friends extends FriendsDB
{

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		int choice;
		String fn,ln,tele, email;
		FriendsDB f = new FriendsDB();
		
		do
		{
			System.out.println("1. List Friends. \n2. Add a Friend. \n3. Remove a Friend. \n4. Find a Friend. \nEnter 0 to quit \nEnter your choice: ");
			choice = input.nextInt();
			
			if(choice == 1)
			{
				System.out.println("Would you like to display friends by first name(1) or last name(2): ");
				choice = input.nextInt();
				f.displayFriends(choice);
			}
			else if(choice == 2)
			{
				System.out.println("Enter Friend's First Name: ");
				fn = input.next();
				System.out.println("Enter Friend's Last Name: ");
				ln = input.next();
				System.out.println("Enter Friend's Telephone Number: ");
				tele = input.next();
				System.out.println("Enter Friend's Email: ");
				email = input.next();
				
			}
			else if(choice == 3)
			{
				
			}
			else if(choice == 4)
			{
				
			}
			
		}while(!(choice == 0));


	}

}
