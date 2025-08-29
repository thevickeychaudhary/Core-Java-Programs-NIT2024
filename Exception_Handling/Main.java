package Exception_Handling;

public class Main 
{
	public static void main(String[] args) 
	{
		try
		{
		  //System.out.println(10/0);
		  
		            //OR
			    
		  throw	new ArithmeticException("I am dividing no by zero");
		}
		catch(Exception e)
		{
			System.err.println("Inside Catch Block");
			System.err.println(e);
		}
	}
}