package MultiThreading;

class fool extends Thread
{
	@Override
	public void run()
	{
		for(int i =0 ; i<=10;i++)
		{
			System.out.println(" Thread  1st is running");
		}
	}
}
class fool1 extends Thread
{
	@Override
	public void run()
	{
		for(int i =0 ; i<=10;i++)
		{
			System.out.println(" Thread 2nd is running");
			
			try {
				Thread.sleep(1000);
			} 
			catch (InterruptedException e)
			{
				System.out.println("thread is interrupted");	
			}
		}
		
		
	}
}
class fool2 extends Thread
{
	@Override
	public void run()
	{
		for(int i =0 ; i<=10;i++)
		{
			System.out.println(" Thread 3rd is running");
		}
		
	}
}

public class DemoThread
{
    public static void main(String args[])
    {
    	fool t1 = new fool();
    	fool1 t2 = new fool1();
    	fool2 t3 = new fool2();
    	
    	t1.start();
    	t2.start();
    	t3.start();
    	
    }
}