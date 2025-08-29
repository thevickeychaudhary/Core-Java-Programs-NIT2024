package poly_co_varient_overriding;


class Super
{
	public void m1()
	{
	}
}
class Sub extends Super
{
	@Override
	public int m1()  //error [int is not compaitable with
	                           //void]
	{
		return 0;
	}
}
public class OverridingDemo7
{
	public static void main(String[] args) 
	{
		Super s1 = new Sub();
		s1.m1();
	}
}

// Note : error, return type int is not compaitable with void.