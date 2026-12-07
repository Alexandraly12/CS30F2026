package Mastery;

import java.util.Scanner;

import Skillbuilders.SearchMergeSort;

public class TernarySearch 
{
	public static void displayArray(int[] array)
	{
		for(int i = 0; i < array.length; i++)
		{
			System.out.println(array[i]  + " ");
		}
		System.out.println("\n");
	}
	
	public static void TernarySearchArray()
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
	}

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

	}

}
