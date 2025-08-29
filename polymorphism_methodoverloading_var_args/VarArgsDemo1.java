package polymorphism_methodoverloading_var_args;

class Test
{
	public void input(int ...x)
	{
		System.out.println("Var args executed");
	}
}

public class VarArgsDemo1 {

	public static void main(String... args) 
	{
		Test t1 = new Test();
		t1.input();
		t1.input(5);
		t1.input(5,10);
		t1.input(5,10,20);
	}

}

//Note : We can pass 0 to n numbewr of parameters.--++---