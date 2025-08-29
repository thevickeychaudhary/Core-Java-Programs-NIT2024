package Exception_Handling;

public class ExceptionPropagationWithChecked
{

	public static void main(String[] args) 
	{
	   System.out.println("Main Method started..");	
	   try
	   {
		   m1();
	   }
	   catch(ClassNotFoundException e)
	   {
		   System.out.println("Handled by main method");
	   }
	   System.out.println("Main Method ended..");	
	}
	
	public static void m1() throws ClassNotFoundException
	{
	   System.out.println("M1 Method started..");	
	   m2();
	   System.out.println("M1 Method ended..");	
	}
	
	public static void m2() throws ClassNotFoundException
	{		
		System.out.println("M2 method Body");		
		
		Class.forName("Sample");
	}
}
