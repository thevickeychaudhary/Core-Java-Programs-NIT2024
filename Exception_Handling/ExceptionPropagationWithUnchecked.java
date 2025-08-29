package Exception_Handling;

public class ExceptionPropagationWithUnchecked {

	public static void main(String[] args) 
	{
	   System.out.println("Main Method started..");	
	  try
	  {
		  m1();
	  }
	  catch(ArithmeticException e)
	  {
		  System.out.println("Handled in main");
	  }
	   System.out.println("Main Method ended..");	
	}
	public static void m1()
	{
	   System.out.println("M1 Method started..");	
	   m2();
	   System.out.println("M1 Method ended..");	
	}
	public static void m2() 
	{		
		//System.out.println(" M2 ");
		throw new ArithmeticException();
		//Class.forName("Sample");
	}
}
