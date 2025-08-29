package poly_instance_operator;

class Alpha
{	
}
class Beta extends Alpha
{	
}
class Gamma extends Beta
{	
}

public class InstanceDemo2 
{
	public static void main(String[] args)
	{
		Gamma g = new Gamma();
		
		if(g instanceof Gamma)
		{
			System.out.println("g is pointing to Gamma Object");
		}
		
		if(g instanceof Beta)
		{
			System.out.println("g is pointing to Beta Memory");
		}
		
		if(g instanceof Alpha)
		{
			System.out.println("g is pointing to Alpha Memory");
		}
		
		if(g instanceof Object)
		{
			System.out.println("g is pointing to Object Memory");
		}
	}
	

}