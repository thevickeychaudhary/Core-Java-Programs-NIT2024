package LamdaExpression;

interface Vehicles
{
	void run();
}

public class LambdaDemo1 {

	public static void main(String[] args) 
	{
		Vehicles car = ()-> System.out.println("Car is running");
		car.run();
		
		Vehicles bike = ()-> System.out.println("Bike is running");
		bike.run();

		Vehicles bus = ()-> System.out.println("Bus is running");
		bus.run();
	}

}
