package MultiThreading;

class Customer11
{
	private double balance = 20000;
	
	public synchronized void withdraw(double amount) 
	{
		System.out.println("Son is going to withdraw...");
		
		if(amount > balance)
		{
			System.out.println("Less amount, Waiting for deposit..");
			try
			{
				wait();  //lock is released
				System.out.println("Got Notification, Going for withdraw");
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
		this.balance = this.balance - amount;
		System.out.println("Amount after withdraw is :"+this.balance);
		
	}
	
	
	public synchronized void deposit(double amount)
	{
	   System.out.println("Going to deposit the amount...");
	   this.balance = this.balance + amount;
	   System.out.println("Deposit Completed, Balance after deposit is :"+this.balance);
	   notify();
	}
	
}

public class ITCDemo4 
{
	public static void main(String[] args)
	{
		Customer11 cust = new Customer11();
		
		Thread son = new Thread()
		{
		   @Override
		   public void run()
		   {
			   cust.withdraw(15000);
		   }
		};
		
		son.start();
		
		Thread father = new Thread()
		{
		   @Override
		   public void run()
		   {
			   cust.deposit(10000);
		   }
		};			
		  
		father.start();
	}

}
