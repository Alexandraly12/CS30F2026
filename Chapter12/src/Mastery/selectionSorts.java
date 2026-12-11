package Mastery;

import java.util.ArrayList;

public class selectionSorts 
{
	/**
	 * Sorts an array of objects from low to high
	 * pre: none
	 * post: objects have been sorted from low to high
	 */
	public static void sortFirst(ArrayList items)
	{
		Object element1, element2;
		
		//Nested for loop
		for(int index = 0; index < items.size(); index++)
		{
			for(int subIndex = index; subIndex < items.size(); subIndex++)
			{
				element1 = items.get(index);
				element2 = items.get(subIndex);
				if(element2.equals(element1))
				{
					items.set(index, element2);
					items.set(subIndex, element1);
				}
			}
		}
	}
	
	public static void sortLast(ArrayList items)
	{
		Object element1, element2;
		
		//Nested for loop
		for(int index = 0; index < items.size(); index++)
		{
			for(int subIndex = index; subIndex < items.size(); subIndex++)
			{
				element1 = items.get(index);
				element2 = items.get(subIndex);
				if(element2.equals(element1))
				{
					items.set(index, element2);
					items.set(subIndex, element1);
				}
			}
		}
	}

}
