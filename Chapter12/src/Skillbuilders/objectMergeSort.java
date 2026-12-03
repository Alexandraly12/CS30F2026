package Skillbuilders;

import java.util.Scanner;

public class objectMergeSort 
{
	public static void displayArray(String[] array)
	{
		for(int i = 0; i < array.length; i++)
		{
			System.out.println(array[i]  + " ");
		}
		System.out.println("\n");
	}
	
	public static void sortArray()
	{
		Scanner input = new Scanner(System.in);
		int numObjects;
		String [] test;
		String items;
		
		System.out.println("Enter number of objects: ");
		numObjects = input.nextInt();
		
		test = new String[numObjects];
		
		for(int i = 0; i < test.length; i++)
		{
			System.out.println("Enter a String: ");
			items = input.next();
			test[i] = items;
		}
		
		System.out.println("Unsorted: ");
		displayArray(test);
		
		mergeSort.sort(test, 0, test.length-1);
		
		System.out.println("Sorted");
		displayArray(test);
	}

	public static void main(String[] args) 
	{
		sortArray();

	}

}
