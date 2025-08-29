package IntterviewQuestion;

class Vehicle
{
	public int getHorsePower()
	{
		return 1000;
	}
	
	public void printHorsePower()
	{
		System.out.println(this.getHorsePower());
	}
	
}
class Car extends Vehicle
{
	public int getHorsePower()
	{
		return 1200;
	}
	
	public void printHorsePower()
	{
		System.out.println(super.getHorsePower());
	}
	
}


public class IQ {

	public static void main(String[] args) 
	{
		Vehicle v = new Car();
		v.printHorsePower();
	}

}