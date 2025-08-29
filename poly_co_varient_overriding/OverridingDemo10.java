package poly_co_varient_overriding;


class A
{
	public Object m1() 
	{
		System.out.println("Super class m1 method");
		return this;
	}
}
class B extends A
{	
	@Override
	public System m1()
	{
		System.out.println("Sub class m1 method");
		return null;
	}
	
	
}
public class OverridingDemo10 {

	public static void main(String[] args) 
	{
		A a1 = new B();
		a1.m1();
	}

}

// While working with co-variant (In the same direction), sub class method return type object, if we can assign to super class  method return then only it is compatible and it is co-variant