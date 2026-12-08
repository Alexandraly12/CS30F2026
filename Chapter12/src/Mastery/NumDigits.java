package Mastery;

import java.util.Scanner;

public class NumDigits 
{
	public static void displayArray(int[] array)
	{
		for(int i = 0; i < array.length; i++)
		{
			System.out.println(array[i]  + " ");
		}
		System.out.println("\n");
	}
	
	public static int numDigits(int num)
	{
		int numDig = num;
		
		if(num <= 9 && num >= -9)
		{
			numDig = 1;
		}
		else if(num >= 9 || num <= -9)
		{
			numDig = 1 + numDigits(num / 10);
		}
		return numDig;
		
	}

	public static void main(String[] args) 
	{
		Scanner input = new Scanner(System.in);
		
		int digits;
		
		System.out.println("Enter an integer: ");
		digits = input.nextInt();
		
		System.out.println( "Integer " + digits + " has " + numDigits(digits) + " digit(s).");

	}

}
