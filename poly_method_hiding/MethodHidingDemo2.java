package poly_method_hiding;

class Super 
{
	public static void m1()  //class
	{
		System.out.println("Super method");
	}
}
class Sub extends Super 
{
	public void m1()  //object
	{		
		System.out.println("Sub method");
	}
}
public class MethodHidingDemo2 
{
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
		
		Super s1 = new Sub();
		s1.m1();
	}
}