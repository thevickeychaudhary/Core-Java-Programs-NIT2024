package MultiThreading;

public class MainThread1 
{
	public static void main(String[] args)
	{
		String name = Thread.currentThread().getName();
		System.out.println("Current Thread Name is :"+name);

	}

}
