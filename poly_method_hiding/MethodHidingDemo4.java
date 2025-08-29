package poly_method_hiding;

class Super4 
{
	public static void m1()  //class  
	{		
		System.out.println("Super World!");
	}
}
class Sub4 extends Super4 
{
	public static void m1()  //class   
	{	
		System.out.println("Sub World!");
		//return 0;
	}
}
public class MethodHidingDemo4 
{
	public static void main(String[] args) 
	{
		Super4 s4 = new Sub4();
		s4.m1();
	}
}