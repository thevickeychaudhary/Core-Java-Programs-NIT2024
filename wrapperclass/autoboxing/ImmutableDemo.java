package wrapperclass.autoboxing;

/*
 * WAP to show that Wrapper classes are immutable so if we modify 
 * try to modify the object then original object will not be
 *  modified.
 */
public class ImmutableDemo 
{

	public static void main(String[] args) 
	{
		@SuppressWarnings("removal")
		Integer i = new Integer(12);
        accept(i);
        System.out.println(i);        
	}
	
	public static void accept(Integer y)
	{
		y = 22;
	      
	}

}

