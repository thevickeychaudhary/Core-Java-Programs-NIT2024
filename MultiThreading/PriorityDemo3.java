package MultiThreading;

class Foo extends Thread
{
	
}

public class PriorityDemo3 
{
	public static void main(String[] args) 
	{
       Thread t = Thread.currentThread();
       t.setPriority(Thread.MAX_PRIORITY);
       
       
       Foo f1 = new Foo();
       System.out.println("Child Thread priority is :"+f1.getPriority());
       
       //f1.setPriority(11); //Invalid [java.lang.IllegalArgumentException]
       
       
       
       

	}

}
