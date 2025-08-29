package CompileTimeConstant;

interface Hello1 
{
   public static final int X =100;
}

public class Hello
{
	public static void main(String args[])
	{
		System.out.println(Hello1.X);
	}
}
