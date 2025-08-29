package Interface_default_keyword;

public class Car implements Vehicle 
{
	@Override
	public void run() 
	{
		System.out.println("Car is running");
	}

	@Override
	public void horn() 
	{
		System.out.println("Car has horn");		
	}
	
	 @Override
	 public void digitalMeter()  //java 8
	 {
		 System.out.println("Digital Meter Facility is Available in the Car");
	 }
}
