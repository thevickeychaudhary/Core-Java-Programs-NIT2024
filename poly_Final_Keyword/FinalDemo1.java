package poly_Final_Keyword;

final class A
{
	private int x = 100;

	public void setData()
	{
		x = 120;
		System.out.println(x);
	}
}
class B extends A 
{   
}
public class FinalDemo1
{
	public static void main(String[] args)
	{
		B b1 = new B();
		b1.setData();		
	}
}

//Note : class A is final so we can't inherit hence we will get compilation error.