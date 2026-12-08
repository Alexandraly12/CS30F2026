package SkillBuilders;

public class Stack2 // LIFO = Last in, FIrst out
{
	private Object[] data;
	private int top;
	
	public Stack2(int maxItems)
	{
		data = new Object[maxItems];
		top = -1; //In Arrays =1 is empty 0 is not
	}
	
	public Object top()
	{
		return(data[top]);
	}
	
	public Object pop() //Returns the item top was pointing to
	{
		top = top -1;
		return(data[top]);
	}
	
	public void push(Object item) //Adds an item to the stack
	{
		if(top < data.length - 1)
		{
			top = top + 1;
			data[top] = item;
		}
	}
	
	public boolean isEmpty()
	{
		if(top == -1)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public int size()
	{
		if(isEmpty())
		{
			return(0);
		}
		else
		{
			return(top + 1);
		}
	}
	
	public void makeEmpty()
	{
		top = -1;
	}
	
}
