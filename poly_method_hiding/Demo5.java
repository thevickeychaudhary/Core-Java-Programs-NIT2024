package poly_method_hiding;

class Base
{
	public static void m1()
	{
		System.out.println("Static Method of Base class");
	}
}
class Derived extends Base
{
	
	public static void m1() //Method Hiding [Static Polymorphism]
	{
		System.out.println("Static Method of Derived class");
	}
}
public class Demo5 
{

	public
 static void main(String[] args) 
	{
		Base b1 = new Derived();
		b1.m1();	
		
	
	}

}