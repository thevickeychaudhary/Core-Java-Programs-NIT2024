package Interface;

interface Alpha1
{
	void m1();
}
interface Beta1 extends Alpha1
{
	void m2();
}
class MyClass implements Beta1
{

	@Override
	public void m1() 
	{
		System.out.println("M1 method Overridden");		
	}

	@Override
	public void m2() 
	{
		System.out.println("M2 method Overridden");		
	}
}

public class ExtendingInterfaceDemo {

	public static void main(String[] args) 
	{
		MyClass m = new MyClass();
		m.m1(); m.m2();

	}

}
