package Skillbuilders;

import java.util.Scanner;

public class ObjectBinarySearch 
{
	public static void displayArray(String[] array)
	{
		for(int i = 0; i < array.length; i++)
		{
			System.out.println(array[i]  + " ");
		}
		System.out.println("\n");
	}
	
	public static void searchObjectArray()
	{
		Scanner input = new Scanner(System.in);
		int numObjects, location;
		String[] test;
		String item;
		
		System.out.println("Enter number of elements");
		numObjects = input.nextInt();
		
		//Populate the array
		test = new String[numObjects];
		
		for(int i = 0; i < test.length; i++)
		{
			System.out.println("Enter a string: ");
			item = input.next();
			test[i] = item;
		}
		
		System.out.println("Unsorted Array: ");
		displayArray(test);
		
		mergeSort.sort(test, 0, test.length - 1);
		
		System.out.println("Sorted Array: ");
		displayArray(test);
		
		//Search in the sorted array
		System.out.println("Enter String to seach for: ");
		item = input.next();
		while(!item.equalsIgnoreCase("end"))
		{
			location = SearchesObj.binarySearch(test, 0, test.length-1, item);
			System.out.println("String at position: " + location);
			
			System.out.println("Enter the string to seach for: ");
			item = input.next();
		}
	}
	
	public static void main(String[] args) 
	{
		searchObjectArray();

	}

}
