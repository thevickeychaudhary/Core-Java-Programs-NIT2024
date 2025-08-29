package poly_co_varient_overriding;

class Alpha
{
}
class Beta extends Alpha
{
}

class Super1
{
	public Alpha m1()
	{
		System.out.println("Super class Method");
		return new Alpha();
	}
}
class Sub1 extends Super1
{
	@Override
	public Beta m1()
	{
		System.out.println("Sub class Method");
		return new Beta();
	}
}
public class OverridingDemo8
{
	public static void main(String[] args) 
	{
		Super1 s1 = new Sub1();
		s1.m1();
	}
}
