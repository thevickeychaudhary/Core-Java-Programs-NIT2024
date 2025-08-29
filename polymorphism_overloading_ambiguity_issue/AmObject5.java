package polymorphism_overloading_ambiguity_issue;

class Test5
{
	public void accept(Object s)
	{
		System.out.println("Object");
	}
	public void accept(String s)
	{
		System.out.println("String");
	}	
}
public class AmObject5 {

	public static void main(String[] args) 
	{
		Test5 t = new Test5();
		t.accept(9);  

	}
}

//Here Object will be executed