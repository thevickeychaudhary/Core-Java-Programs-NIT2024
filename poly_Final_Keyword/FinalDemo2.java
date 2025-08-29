package poly_Final_Keyword;

final class Test
{
	private int data = 100;

	public Test(int data)
	{
		this.data = data;
		System.out.println("Data value is :"+data);
	}
}
public class FinalDemo2 
{
	public static void main(String[] args) 
	{
		Test t1 = new Test(200);
		
	}
}

//Note : for final class we can create object as well as we can modify the data.