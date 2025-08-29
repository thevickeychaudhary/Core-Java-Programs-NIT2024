package poly_co_varient_overriding;

class Super9
{
	public Super9 m1()
	{
		System.out.println("Super class Method");
		return this;
	}
}
class Sub9 extends Super9
{
	@Override
	public Sub9 m1()
	{
		System.out.println("Sub class Method");
		return this;
	}
}
public class OverridingDemo9
{
	public static void main(String[] args) 
	{
		Super9 s1 = new Sub9();
		s1.m1();
	}
}