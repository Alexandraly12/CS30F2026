package SkillBuilders;

public class stack2Test {

	public static void main(String[] args) 
	{
		Stack2 s2 = new Stack2(3);
		
		s2.push("Red");
		s2.push("Green");
		s2.push("Yellow");
		
		System.out.println("Top of Stack: " + s2.top());
		
		System.out.println("Size of StacK: " + s2.size());
		
		s2.pop();
		
		System.out.println("Top of Stack: " + s2.top());
	}

}
