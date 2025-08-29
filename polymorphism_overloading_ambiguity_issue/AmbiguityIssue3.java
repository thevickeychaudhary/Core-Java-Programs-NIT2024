package polymorphism_overloading_ambiguity_issue;

class Test3
{
	public void accept(int ...d)
	{
		System.out.println("int");
	}
	public void accept(char ...d)
	{
		System.out.println("char");
	}	
}
public class AmbiguityIssue3 {

	public static void main(String[] args) 
	{
		Test3 t = new Test3();
		t.accept();
	}
}

//char will be executed becoz char is more specific type.