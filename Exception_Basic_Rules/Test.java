public class Test 
{
	public static void main(String[] args) 
	{
		try
		{
	          //try block is not throwing checked exception
		  //i.e. InterruptedException
		}
		//catch (InterruptedException e) //error Checked
		catch (ArithmeticException e) //valid   unchecked
		{
		}

	}
}