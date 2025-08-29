package wrapperclass.autoboxing;

//String is also an immutable class as shown in the program.



public class ImmutableDemo2
{
	public static void main(String[] args) 
	{
		String str = "india";
		accept(str);
		System.out.println(str);
	}
	
	public static void accept(String s1)
	{
		s1 = "Hyd";
		//System.out.println(s1);
	}

}
