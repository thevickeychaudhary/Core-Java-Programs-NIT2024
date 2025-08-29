package poly_method_hiding;

class Super3 
{
	public  void m1()  //Object
	{	
		System.out.println("Super method");
	}
}
class Sub3 extends Super3 
{
	public static void m1()  //class
	{		
		System.out.println("Sub method");
	}
}
public class MethodHidingDemo3 
{
	public static void main(String[] args) 
	{
		Super3 s1 = new Sub3();
		s1.m1();
	}
}
