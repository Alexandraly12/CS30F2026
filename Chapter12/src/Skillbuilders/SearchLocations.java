package Skillbuilders;

import java.util.Scanner;

public class SearchLocations 
{
	public static void displayArray(int[] array)
	{
		for(int i = 0; i < array.length; i++)
		{
			System.out.println(array[i]  + " ");
		}
		System.out.println("\n");
	}
	
	public static void searchIntArray()
	{
		Scanner input = new Scanner(System.in);
		int numItems, searchNum, location;
		int[] test;
		
		System.out.println("Enter number of elements");
		numItems = input.nextInt();
		
		test = new int[numItems];
		for(int i = 0; i < test.length; i++)
		{
			test[i] = (int)(101 * Math.random());
		}
		
		System.out.println("Unsorted:");
		displayArray(test);
		
		SearchMergeSort.mergesort(test, 0, test.length - 1);
		
		System.out.println("Sorted: ");
		displayArray(test);
		
		System.out.println("Enter a number to search for: ");
		searchNum = input.nextInt();
		
		while(searchNum != -1)
		{
			location = Searches.binarySearch(test, 0, test.length-1, searchNum);
			System.out.print("Number at position: " + location);
			
			System.out.print("\nEnter a number to search for: ");
			searchNum = input.nextInt();
		}
	}
	
	public static void main(String[] args) 
	{
		searchIntArray();

	}

}
