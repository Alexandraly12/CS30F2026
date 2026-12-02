package Skillbuilders;

public class insertionSort 
{
	public static void insertSort(Comparable[] items)
	{
		Comparable temp;
		int previousIndex;
		
		for(int i = 1; i < items.length; i++)
		{
			temp = items[i];
			previousIndex = i - 1;
			
			while((items[previousIndex].compareTo(temp) > 0) && (previousIndex > 0))
			{
				items[previousIndex + 1] = items[previousIndex];
				previousIndex -= 1; // Decrease index to compare current item with previous item
			}
			if(items[previousIndex].compareTo(temp) > 0)
			{
				items[previousIndex + 1] = items[previousIndex];
				items[previousIndex] = temp;
			}
			else
			{
				items[previousIndex + 1] = temp;
			}
		}
	}
}
