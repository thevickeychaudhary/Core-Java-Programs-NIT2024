package poly_overriding_upcasting;

class Bird
{
  public void fly()
  {
	  System.out.println("Generic Bird is flying");
  }
}
class Parrot extends Bird
{
	 public void fly()
	  {
		  System.out.println("Parrot Bird is flying");
	  }
}

class Sparrow extends Bird
{
	 public void fly()
	  {
		  System.out.println("Sparrow Bird is flying");
	  }
}

public class overridingDemo1 
{
	public static void main(String[] args) 
	{
		Bird b1 = null;
		
		b1 = new Parrot();  b1.fly();  //Dynamic Method Dispatch
		b1 = new Sparrow();  b1.fly();  //Dynamic Method Dispatch
		
	}

}