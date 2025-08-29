package polymorphism_overloading_ambiguity_issue;

class Test4
{
	public void accept(int d, long l)
	{
		System.out.println("int-long");
	}
	public void accept(long s, int i)
	{
		System.out.println("long-int");
	}	
}
public class AmDemo4 {

	public static void main(String[] args) 
	{
		Test4 t = new Test4();
		t.accept(9,9); 
	}
}


//Here We will get ambiguity issue.