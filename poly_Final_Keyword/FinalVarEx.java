package poly_Final_Keyword;

class A10
{
	final int A10 = 200;   
	
	public void setData()
	{
		// A = 10;   // re- assigment is not possible due to final keyword
		 System.out.println("A value is :"+A10);
	}
}
class FinalVarEx 
{
	public static void main(String[] args) 
	{
	 // final A10 a1 = new A10(); // re- assigment is not possible due to final keyword
		 A a1 = new A();
		a1.setData();
		
		a1 = new A(); 
		a1.setData();
	}
}
