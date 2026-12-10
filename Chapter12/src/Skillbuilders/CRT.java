package Skillbuilders;

public class CRT 
{
	public void ct(int n)
	{
		System.out.println("Starting " + n);
		if(n > 0)
		{
			ct(n/3);
			System.out.println("Middle " + n);
		}
	}
	public static void main(String[] args)
	{
		
		System.out.print(ct(13));

	}

}
