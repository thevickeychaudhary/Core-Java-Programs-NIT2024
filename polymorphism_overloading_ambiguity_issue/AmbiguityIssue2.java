package polymorphism_overloading_ambiguity_issue;

class Test1
{
	public void accept(int d)
	{
		System.out.println("int");
	}
	public void accept(char d)
	{
		System.out.println("char");
	}	
}
public class AmbiguityIssue2 {

	public static void main(String[] args) 
	{
		Test1 t = new Test1();
		t.accept(6);


	}
}

//Here 6 is int type so int will be executed.