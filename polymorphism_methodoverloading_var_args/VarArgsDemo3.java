package polymorphism_methodoverloading_var_args;

//We can hetrogeneous types of data


class Hetro
{
	public void acceptHetro(Object ...x) 
	{
		for(Object y : x)
		{
			System.out.println(y);
		}
	}
}

public class VarArgsDemo3 {

	public static void main(String[] args) 
	{
		Hetro h = new Hetro();
		h.acceptHetro(12,89.90,'C',34.89, new String("NIT"),"hyd");

	}

}