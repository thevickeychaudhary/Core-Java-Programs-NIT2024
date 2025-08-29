package MultiThreading;

class UserThread1 extends Thread
{
	
}

public class PriorityDemo2 {

	public static void main(String[] args) 
	{
		int priority = Thread.currentThread().getPriority();
        System.out.println("Main Thread priority is :"+priority);
        
        UserThread1 ut = new UserThread1();
        System.out.println("User Thread priority is :"+ut.getPriority());
              
        
	}

}
