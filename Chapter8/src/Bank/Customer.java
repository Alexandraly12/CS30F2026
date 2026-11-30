package Bank;

import java.util.Scanner;

/**
 * Customer class.
 */

public class Customer {
	private String firstName, lastName;

	//create String variables street, city, province, postal code	
	private String street, city, province, postalCode;
	
	Scanner input = new Scanner(System.in);
	/**
	 * constructor
	 * pre: none
	 * post: A Customer object has been created. 
	 * Customer data has been initialized with parameters.
	 */
	public Customer(String fName, String lName, String st, String City, String prov, String post) //modify constructor to include street, city, province, postal code
	{
		firstName = fName;
		lastName = lName;
		//reflect the changes in the parameter
		street = st;
		city = City;
		province = prov;
		postalCode = post;
	}
	

	//create changeCity method that asks the user their city and records city in a variable above
	public void changeCity(String c)
	{
		System.out.println("Enter your city: ");
		c = input.next();
		city = c;
	}
	//create changeStreet method that asks the user their street and records street in a variable above
	public void changeStreet(String s)
	{
		System.out.println("Enter your street: ");
		s = input.next();
		street = s;
	}
	//create changeProvince method that asks the user their province and records province in a variable above
	public void changeProvince(String p)
	{
		System.out.println("Enter your province: ");
		p = input.next();
		province = p;
	}
	//create changePostalCode method that asks the user their postal code and records postal code in a variable above
	public void changePostalCode(String pc)
	{
		System.out.println("Enter your postal code: ");
		pc = input.next();
		province = pc;
	}


	/** 
	 * Returns a String that represents the Customer object.
	 * pre: none
	 * post: A string representing the Customer object has 
	 * been returned.
	 */
	public String toString() {
		String custString;

		//update this string so that it contains the street, city, province, and postal code
		custString = firstName + " " + lastName + "\nAddress: " + street + ", " + city + ", " + province + ", " + postalCode;
	 	return(custString);
	}

}

